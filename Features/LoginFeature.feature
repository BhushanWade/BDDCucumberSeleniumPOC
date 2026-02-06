Feature: Login

Scenario: Successfull Login with valid Credentials
	Given User Launch Chrome Browser
	When User open URL "https://naveenautomationlabs.com/opencart/index.php?route=account/login"
	And User enter valid email as "wade.bhushan+102@gmail.com" and User enter valid password as "Bhushan@123"
	And User click on Login button
	Then Page Title should be "My Account"
	When User click on Logout link
	Then Page Title should be "Account Logout"
	And Close the Browser	