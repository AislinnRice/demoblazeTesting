Scenario: User completes a successful purchase
Given I am logged in as a user
And I have products in my cart
When I navigate to the Cart
And I select the Place Order button
Then the Place Order pop-up is displayed

When I enter valid order details
And I select the Purchase button
Then the order confirmation is displayed with correct information

When I select OK
Then I am returned to the Home page
And the cart is empty