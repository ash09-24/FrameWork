Feature: It covers login and logout scenarios/Test cases

  Background: Pre-Requisite for 'LoginLogout' feature file scenario's
    Given Verify user navigates the URL successful


  @LoginTests @RegressionTest
  Scenario: Verify login functionality with valid credentials for actiTime
#    Given Verify user navigates the URL successful
    Then Verify user login to actiTime successful
      | userName | password |
      | admin    | manager  |
    And Verify user logout from the actiTime


  @LoginTests @RegressionTest
  Scenario: Verify login functionality with in-valid credentials for actiTime
#    Given Verify user navigates the URL successful
    Then Verify user login to actiTime successful
      | userName | password |
      | admin1   | manager1 |

  @LoginTests @RegressionTest-2
  Scenario: Verify login functionality with valid credentials for actiTime
#    Given Verify user navigates the URL successful
    Then Verify user login to actiTime successful
      | userName | password |
      | admin    | manager  |
    And Verify user logout from the actiTime