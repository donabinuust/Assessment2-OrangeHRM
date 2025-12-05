@logout
Feature: logout of the website
Given: User is in the login page
Scenario: user logs out of the website
When user enters "<username>" and "<password>"
And user clicks the logout button
Then user is logged out