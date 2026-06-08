Feature: Login Functionality

Scenario Outline: Login with valid credentials

Given user opens browser
And user enters application url
When user enters "<email>" and "<password>"
And clicks on login button
Then user should login successfully

Examples:
| email                    | password |
| susovan@gmail.com    | 26092001    |