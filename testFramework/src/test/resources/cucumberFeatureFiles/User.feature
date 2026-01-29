Scenario: User signs up and logs in successfully

Given I am on the Home page
When I navigate to the Sign Up tab
And I enter a new UserName and Password
And I select the Sign Up button
Then the message "Sign up successful." is displayed
And I am logged into my account
And I am redirected to the Home page
And the Welcome UserName message is displayed