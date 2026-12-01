Feature: RPA Challenge Form Automation

  Scenario: Complete RPA Challenge Form
    Given User navigates to the RPA Challenge application
    And User fills the form with:
| FirstName | LastName | CompanyName | RoleInCompany | Address  | Email           | PhoneNumber |
| John      | Smith    | Khan LLC    | QA Automation | New York | john@gmail.com  | 5551234567  |
| Patrick      | Smith    | Khan LLC    | QA Automation | New York | john@gmail.com  | 5551234567  |
    And User submits the form
    Then The next record should be displayed