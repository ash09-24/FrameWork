Feature: It covers user functionality scenarios/Test cases

  @UserScenario @RegressionTest
  Scenario: Verify create and delete user functionality
    Given Verify user navigates the URL successful
    Then Verify user login to actiTime successful
      | userName | password |
      | admin    | manager  |
    And Verify create user functionality in actiTime
      | user_FirstName | user_LastName | user_email      | user_UserName | user_password | user_RetypePassword |
      | sg             | user1         | sg.user1@sg.com | sguser1       | M$rcury@1     | M$rcury@1           |
    Then Verify delete user functionality in actiTime
    And Verify user logout from the actiTime