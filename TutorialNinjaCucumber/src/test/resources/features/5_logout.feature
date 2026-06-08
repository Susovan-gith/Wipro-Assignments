Feature: Logout Functionality

Scenario: Logout successfully
Given user is logged in
When user clicks logout
Then user should logout successfully