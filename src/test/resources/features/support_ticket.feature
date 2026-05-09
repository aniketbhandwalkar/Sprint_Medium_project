@SupportPortal
Feature: Customer Support Ticket Validation
  As a QA engineer
  I want to validate the support ticket creation workflow
  Using DemoQA WebTables as a mock environment

  Background:
    Given the user navigates to the DemoQA WebTables page

  # ===================== POSITIVE SCENARIOS =====================

  @Positive
  Scenario: Successfully create a support ticket with all valid fields
    When the user clicks the Add button
    And the user fills in the ticket form with the following details:
      | firstName | lastName | email                 | age | department | salary |
      | John      | Doe      | john.doe@company.com  | 1   | Billing    | 10001  |
    And the user submits the form
    Then the ticket should appear in the WebTable with email "john.doe@company.com"

  # ===================== NEGATIVE SCENARIOS =====================

  @Negative
  Scenario Outline: Validate form with invalid or missing fields
    When the user clicks the Add button
    And the user fills in the ticket form with the following details:
      | firstName   | lastName   | email   | age   | department   | salary   |
      | <firstName> | <lastName> | <email> | <age> | <department> | <salary> |
    And the user submits the form
    Then the form should remain open indicating a validation error

    Examples:
      | firstName | lastName | email              | age | department | salary | scenario            |
      |           | Doe      | test@company.com   | 1   | Billing    | 10002  | Missing first name  |
      | Jane      | Smith    |                    | 2   | Support    | 10003  | Missing email       |
      | Jane      | Smith    | invalid-email      | 3   | Support    | 10004  | Invalid email format|
      | Jane      | Smith    | jane@company.com   |     | Support    | 10005  | Missing priority    |
      | Jane      | Smith    | jane@company.com   | 4   |            | 10006  | Missing category    |
