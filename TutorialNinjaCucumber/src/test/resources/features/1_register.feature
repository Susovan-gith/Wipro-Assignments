Feature: Register Functionality

Scenario: Register with valid details
Given user opens browser
And user navigates to register page
When user enters registration details
And clicks on continue button
Then account should be created successfully