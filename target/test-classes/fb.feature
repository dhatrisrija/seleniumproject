Feature: Testing login page
 
Scenario:	Validate the login functionality
Given User is on the facebook login page
When user enter username and password
And clicks on login button
Then user should be in home page
And close the browser