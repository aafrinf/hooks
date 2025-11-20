Feature: OrangeHRM Login

  Scenario: Successful login with valid credentials
    Given I open the OrangeHRM login page
    When I enter username "Admin" and password "admin123"
    And I click on the login button
    Then I should see the dashboard

  Scenario: Unsuccessful login with invalid credentials
    Given user open the OrangeHRM login page
    When user enter username "InvalidUser" and password "wrongPassword"
    And user click on the login button
    Then user should see an error message "Invalid credentials"
