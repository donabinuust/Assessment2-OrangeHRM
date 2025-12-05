@login
Feature: Login to the website
Background: 
Given User is in the login page

@loginvalid
Scenario Outline: User enters valid credentials
When user enters "<username>" and "<password>"
Then user is taken to the dashboard

Examples:
	|	username	|	password	|
	|	Admin		|	admin123	|

@logininvalid
Scenario Outline: User enters invalid credentials
When user enters "<username>" and "<password>"
Then user is unable to log in

Examples:
	|	username	|	password	|
	|	admin		|	admin123	|