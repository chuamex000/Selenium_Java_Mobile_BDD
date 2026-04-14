Feature: ApiDemos Animation Test

  Scenario: Verify Animation Cloning functionality
    Given I open the ApiDemos app
    When I click on Animation and Cloning
    And I click the Run button
    Then The animation should start successfully

  Scenario: Verify Animation Loading functionality
    Given I open the ApiDemos app
    When I click on Animation and Loading
    And I click the Run button
    Then The loading animation should start successfully