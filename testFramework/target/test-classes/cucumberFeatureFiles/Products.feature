Scenario: Guest user browses products and views product details

Given I am a guest user on the Home page
When I select a Category from the side menu
Then the correct Category products are displayed
When I select a Product from the product list
Then I am taken to the Product page
And the correct Product information is displayed