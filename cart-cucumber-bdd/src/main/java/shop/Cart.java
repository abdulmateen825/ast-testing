package shop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** A small in-memory shopping cart; all prices and business rules live here. */
public class Cart {
    private static final Map<String, BigDecimal> CATALOGUE = Map.of(
            "Pen", new BigDecimal("2.00"),
            "Notebook", new BigDecimal("5.00"),
            "Backpack", new BigDecimal("40.00"),
            "Headphones", new BigDecimal("60.00"));
    private static final int MAX_UNITS_PER_ITEM = 10;
    private static final BigDecimal SHIPPING_FEE = new BigDecimal("5.00");
    private final Map<String, Integer> items = new LinkedHashMap<>();
    private BigDecimal discountRate = BigDecimal.ZERO;

    public void addItem(String item, int quantity) {
        if (quantity < 1) throw new InvalidQuantityException();
        BigDecimal price = CATALOGUE.get(item);
        if (price == null) throw new IllegalArgumentException("Unknown item: " + item);
        int newQuantity = items.getOrDefault(item, 0) + quantity;
        if (newQuantity > MAX_UNITS_PER_ITEM) throw new ItemLimitExceededException();
        items.put(item, newQuantity);
    }

    public void removeItem(String item) {
        items.remove(item);
    }

    public boolean contains(String item) {
        return items.containsKey(item);
    }

    public int quantityOf(String item) {
        return items.getOrDefault(item, 0);
    }

    public Map<String, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public BigDecimal subtotal() {
        BigDecimal result = BigDecimal.ZERO;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            result = result.add(CATALOGUE.get(entry.getKey()).multiply(BigDecimal.valueOf(entry.getValue())));
        }
        return result.setScale(2, RoundingMode.HALF_UP);
    }

    public void applyDiscount(String code) {
        switch (code) {
            case "SAVE10" -> discountRate = new BigDecimal("0.10");
            case "SAVE20" -> {
                if (subtotal().compareTo(new BigDecimal("100.00")) < 0) throw new DiscountNotEligibleException();
                discountRate = new BigDecimal("0.20");
            }
            default -> throw new InvalidDiscountCodeException();
        }
    }

    public BigDecimal discountedSubtotal() {
        return subtotal().multiply(BigDecimal.ONE.subtract(discountRate)).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal shipping() {
        if (items.isEmpty()) return BigDecimal.ZERO.setScale(2);
        return discountedSubtotal().compareTo(new BigDecimal("50.00")) >= 0 ? BigDecimal.ZERO.setScale(2) : SHIPPING_FEE;
    }

    public BigDecimal total() {
        return discountedSubtotal().add(shipping()).setScale(2, RoundingMode.HALF_UP);
    }

    public static class InvalidQuantityException extends IllegalArgumentException {
        public InvalidQuantityException() { super("Quantity must be at least 1"); }
    }
    public static class ItemLimitExceededException extends IllegalArgumentException {
        public ItemLimitExceededException() { super("Cannot exceed 10 units of an item"); }
    }
    public static class InvalidDiscountCodeException extends IllegalArgumentException {
        public InvalidDiscountCodeException() { super("Invalid code"); }
    }
    public static class DiscountNotEligibleException extends IllegalArgumentException {
        public DiscountNotEligibleException() { super("SAVE20 requires a subtotal of at least $100"); }
    }
}
