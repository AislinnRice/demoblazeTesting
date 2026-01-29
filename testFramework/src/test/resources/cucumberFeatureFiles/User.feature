Feature: As a new Shopper, i create and account, add Items and complete purchase

  Scenario: User signs up and logs in successfully

    Given I am a guest on the Home page
    When I navigate to the Sign Up tab
    And I create a new user account
    Then The message 'Sign up successful.' is displayed
    Then I verify i am on the Home page
    And I go to the login Page
    Then I enter my login details for my new account
    And the Welcome UserName message is displayed