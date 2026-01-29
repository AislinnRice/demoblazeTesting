Feature: Cart Management Tests

  Scenario: User manages items in the cart

    Given I am a guest on the Home page
    When I select the first Product
    Then I verify the first Product Details
    And I add the product to the cart
    And I return to the Home Page

    When I select the second Product
    Then I verify the second Product Details
    And I add the product to the cart
    And I return to the Home Page

    When I select the third Product
    Then I verify the third Product Details
    And I add the product to the cart
    And I return to the Home Page

    Then I go to the Cart Page
    Then I verify all the products are in the cart
    And I verify the total value of the basket is correct
    And I delete a product from the cart
    Then I verify all the products are in the cart after deleting one
    And I verify the total value of the basket is correct after delete

