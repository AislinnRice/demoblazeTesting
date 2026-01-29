Scenario: Logged-in user cart persists after logout and login

Given I am logged in as a user
When I add multiple products to my cart
And I navigate to the Cart
Then the cart displays all added products
When I log out
And I log back in with valid credentials
And I navigate to the Cart
Then the previously added products are still in the cart