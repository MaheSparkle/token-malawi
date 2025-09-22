Feature: Create offline token


Background: 

Given launch browser and load url
When Provide valid username and password then hit login button
Then validate that the user logged in successfully 

Scenario: offline token
When Click the token field 
And provide valid ARN number 
And select application type,service type from dropdown and hit create token button
Then validate that the token details are displayed successfully



#comment