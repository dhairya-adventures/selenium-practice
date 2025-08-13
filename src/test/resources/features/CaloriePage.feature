Feature: Calculate Calorie Intake

  As a user of the Calorie Calculator website
  I want to enter my details into the calculator
  So that I can find out my recommended daily calorie intake

  Background:
    Given I am on the Calorie Calculator website

  Scenario: Valid data input
    Given I have entered valid age weight and height
    When I click on the Calculate button
    Then I should be shown the result page with the calculated calorie counts

  Scenario Outline: Invalid data input
    Given I have entered invalid "<age>" "<height>" and "<weight>"
    When I click on the Calculate button
    Then I should see the error message "<error_message>"

    Examples:
      | height | weight | age | error_message                                    |
      | 0      | 50     | 20  | positive numbers only                            |
      | 100    | 0      | 30  | positive numbers only                            |
      | 170    | 60     | 0   | positive numbers only                            |

  Scenario: Clearing the field values for a new calculation
    When I click on the Clear button
    Then All the fields in the calculator should be cleared
