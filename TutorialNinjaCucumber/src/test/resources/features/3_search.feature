Feature: Search Product

Scenario: Search valid product
Given user opens search page
When user enters product name
And clicks on search button
Then product should display successfully