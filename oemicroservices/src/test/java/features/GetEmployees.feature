Feature: Employee API
  As an API consumer I can list, view and add employees.

  Scenario: View the full employee list
    Given user hits the GET "/employees" endpoint
    Then user should be able to see the complete list of employees

  Scenario: View one employee by id
    Given user hits the GET "/employees/2" endpoint
    Then the response status should be 200
    And the employee name should be "Lizzy"

  Scenario: Add a new employee
    When user adds an employee with id 10 and name "Priya"
    Then the response status should be 200
    And the employee list should contain "Priya"
