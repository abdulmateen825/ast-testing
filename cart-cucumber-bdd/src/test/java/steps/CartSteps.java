package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.Scenario;
import org.junit.jupiter.api.Assertions;
import shop.Cart;
import support.World;

import java.math.BigDecimal;
import java.util.Map;

public class CartSteps {
    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.reset();
    }

    @After
    public void tearDown() {
        world.caughtException = null;
    }

    @AfterStep
    public void reportFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            String message = "A cart step failed in: " + scenario.getName();
            System.err.println(message);
            scenario.attach(message, "text/plain", "failure-context");
        }
    }

    @ParameterType("\\$\\d+(?:\\.\\d{1,2})?")
    public BigDecimal money(String value) {
        return new BigDecimal(value.substring(1));
    }

    @ParameterType("[A-Z][A-Z0-9]*")
    public String discountCode(String code) {
        return code;
    }

    @Given("the customer starts with an empty cart")
    public void emptyCart() {
        Assertions.assertTrue(world.cart.getItems().isEmpty());
    }

    @Given("the customer adds {int} {string} items")
    public void addItems(int quantity, String item) {
        try {
            world.cart.addItem(item, quantity);
        } catch (RuntimeException exception) {
            world.caughtException = exception;
        }
    }

    @When("the customer tries to add {int} {string} items")
    public void tryAddItems(int quantity, String item) {
        addItems(quantity, item);
    }

    @When("the customer adds these items")
    public void addItemsFromTable(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            addItems(Integer.parseInt(row.get("quantity")), row.get("item"));
        }
    }

    @When("the customer removes the {string} item")
    public void removeItem(String item) {
        world.cart.removeItem(item);
    }

    @When("the customer applies the {discountCode} discount code")
    @When("the shopper enters discount {discountCode}")
    public void applyDiscount(String code) {
        try {
            world.cart.applyDiscount(code);
        } catch (RuntimeException exception) {
            world.caughtException = exception;
        }
    }

    @Then("the cart contains {int} {string} items")
    public void quantityIs(int quantity, String item) {
        Assertions.assertEquals(quantity, world.cart.quantityOf(item));
    }

    @Then("the cart does not contain the {string} item")
    public void itemIsAbsent(String item) {
        Assertions.assertFalse(world.cart.contains(item));
    }

    @Then("the subtotal is {money}")
    public void subtotalIs(BigDecimal expected) {
        Assertions.assertEquals(0, expected.compareTo(world.cart.subtotal()));
    }

    @Then("the discounted subtotal is {money}")
    public void discountedSubtotalIs(BigDecimal expected) {
        Assertions.assertEquals(0, expected.compareTo(world.cart.discountedSubtotal()));
    }

    @Then("shipping is {money}")
    public void shippingIs(BigDecimal expected) {
        Assertions.assertEquals(0, expected.compareTo(world.cart.shipping()));
    }

    @Then("the total is {money}")
    public void totalIs(BigDecimal expected) {
        Assertions.assertEquals(0, expected.compareTo(world.cart.total()));
    }

    @Then("the error message is {string}")
    public void exactErrorMessage(String expected) {
        Assertions.assertNotNull(world.caughtException, "Expected an error");
        Assertions.assertEquals(expected, world.caughtException.getMessage());
    }

    @Then("the discount result is {string}")
    public void discountResult(String expected) {
        if (expected.equals("applied")) {
            Assertions.assertNull(world.caughtException);
        } else {
            Assertions.assertNotNull(world.caughtException);
            Assertions.assertEquals(expected.substring("rejected: ".length()), world.caughtException.getMessage());
        }
    }
    @Given("the customer adds the basket {string}")
    public void addBasket(String basket) {
        for (String entry : basket.split(",")) {
            String[] itemAndQuantity = entry.split(":");
            addItems(Integer.parseInt(itemAndQuantity[1]), itemAndQuantity[0]);
        }
    }
}
