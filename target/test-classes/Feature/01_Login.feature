Feature: Token Login page 

Scenario: Validate the login functionality with valid credentials
Given launch browser and load url
When Provide valid username and password then hit login button
Then validate that the user logged in successfully