Feature: SauceDemo Login using DDT
  As a registered user of the Swag Labs e-commerce site
  I want to be able to verify login functionality for multiple users

Scenario Outline: Successful Login with valid Credentials using DDT

	Given User launches Chrome browser
	When User opens SauceDemo URL "https://www.saucedemo.com/"
	And User enters UserName as "<UserName>" and Password as "<Password>"
	And User clicks on Login
	Then Page Title should be "Swag Labs"
	And User search for a product "Sauce Labs Bolt T-Shirt"
	And User closes the browser
	
Examples:

|UserName|Password|
|standard_user|secret_sauce|
#|locked_out_user|secret_sauce|