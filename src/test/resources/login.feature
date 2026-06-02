Feature: login functionality

  Scenario: Login with valid credentials
  Given user should be on login page
  When user enter valid usernaem and password
  And user click on login button successfully 
  Then Verif user shoyld navigate to home page