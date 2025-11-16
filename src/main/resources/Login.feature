@Smoke @Functional @Regression 
Feature: Login function test
Description: Login should pass with valid credentials 
Background:
Given Open any browser
And Go to the application with link

@positive  @SB-09 
Scenario: Login should pass with valid credential

When Put valid user
And Put valid password
And Click the login button
Then Login should be successful & logout button should visible 

@Negative  @SB-10 
Scenario: Login should fail with valid username and invalid password

When Put valid user
And Put invalid password
And Click the login button
Then Login should be failed & logout button should not be visilbe

@Negative @SB-11
Scenario: Login should fail with invalid username and invalid password

When the user enters a invalid username
And the user enters a invalid password
And Click the login button
Then the login should be failed & logout button should not be visible

@Negative @SB-12
Scenario: Login should fali with invalid username and valid password

When the user enters a invalid username
And the user enters a valid password
And Click the login button
Then the login should be failed & logout button should not be visible

@Negative @SB-13
Scenario: Login should fail with Null username and Null password

When the user enters a empty username
And the user enters a empty password
And Click the login button
Then the login should be failed & logout button should not be visible

@Negative @SB-14
Scenario: Login should fail with valid username and Null password

When the user enters a valid username
And the user enters a empty password
And Click the login button
Then the login should be failed & logout button should not be visible

@Negative @SB-15
Scenario: Login should fail with Null username and valid password

When the user enters a empty username
And the user enters a valid password
And Click the login button
Then the login should be failed & logout button should not be visible

