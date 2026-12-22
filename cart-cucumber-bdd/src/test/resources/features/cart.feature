Feature: Shopping cart totals and discounts
  Customers can manage their items and see a correct total, including discounts and shipping.

  Background:
    Given the customer starts with an empty cart

  @smoke @regression
  Scenario: Add one item
    When the customer adds 2 "Pen" items
    Then the cart contains 2 "Pen" items
    And the subtotal is $4.00

  @smoke @regression
  Scenario: Adding the same item twice accumulates the quantity
    When the customer adds 2 "Pen" items
    And the customer adds 3 "Pen" items
    Then the cart contains 5 "Pen" items

  @regression
  Scenario: Remove an item
    Given the customer adds 1 "Notebook" items
    When the customer removes the "Notebook" item
    Then the cart does not contain the "Notebook" item

  @smoke @regression
  Scenario: An empty cart total is zero
    Then the total is $0.00

  @regression
  Scenario: Subtotal for mixed items
    When the customer adds these items
      | item       | quantity |
      | Pen        | 2        |
      | Notebook   | 1        |
      | Backpack   | 1        |
    Then the subtotal is $49.00

  @smoke @regression
  Scenario: Shipping is charged below the free shipping threshold
    Given the customer adds 1 "Backpack" items
    Then shipping is $5.00

  @regression
  Scenario: Shipping is free at the threshold
    Given the customer adds 1 "Headphones" items
    Then shipping is $0.00

  @negative @regression
  Scenario: Reject a quantity of zero
    When the customer tries to add 0 "Pen" items
    Then the error message is "Quantity must be at least 1"

  @negative @regression
  Scenario: Reject an eleventh unit of one item
    Given the customer adds 10 "Pen" items
    When the customer tries to add 1 "Pen" items
    Then the error message is "Cannot exceed 10 units of an item"

  @negative @regression
  Scenario: Removed items must not remain in the cart
    Given the customer adds 1 "Pen" items
    When the customer removes the "Pen" item
    Then the cart does not contain the "Pen" item

  @regression
  Scenario Outline: Discounts and shipping follow the cart thresholds
    Given the customer adds the basket "<basket>"
    When the customer applies the <code> discount code
    Then the discounted subtotal is <discountedSubtotal>
    And shipping is <shipping>
    And the discount result is "<result>"

    Examples:
      | basket                                  | code   | discountedSubtotal | shipping | result                                      |
      | Backpack:2                              | SAVE10 | $72.00             | $0.00    | applied                                     |
      | Backpack:1,Headphones:1                 | SAVE20 | $80.00             | $0.00    | applied                                     |
      | Pen:7,Notebook:9,Backpack:1             | SAVE20 | $99.00             | $0.00    | rejected: SAVE20 requires a subtotal of at least $100 |
      | Backpack:1                              | BOGUS  | $40.00             | $5.00    | rejected: Invalid code                     |
      | Backpack:1,Notebook:1,Pen:2             | NONE   | $49.00             | $5.00    | rejected: Invalid code                     |
      | Headphones:1                            | NONE   | $60.00             | $0.00    | rejected: Invalid code                     |

  @negative @regression
  Scenario: Reject an invalid discount code
    Given the customer adds 1 "Pen" items
    When the shopper enters discount BOGUS
    Then the error message is "Invalid code"
