Feature: OrangeHRM Login 
	As an Admin of the Orange HRM site
    I want to be able to securely log into the system with valid credentials
    So that I can access the administrative dashboard and manage employee records
  
Background: Successful Login with valid Credentials, common step for all scenarios

	Given User launches Chrome browser
	When User opens OrangeHRM URL "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
	And User enters UserName as "Admin" and Password as "admin123" in OrangeHRM Site
	When User clicks on Login in OrangeHRM Site
	Then Page Title should be "OrangeHRM"
	
    Scenario: Search for UserName1	
	When User clicks on Admin Menu item in OrangeHRM Site
	And User enters UserName as "Jobinsam@6742" in OrangeHRM Site Search
	When User clicks on Search in OrangeHRM Site Search
	Then User should find UserName as "Jobinsam@6742" in OrangeHRM Site Search Table
	#And User clicks on Logout
	And User closes the browser
	
	Scenario: Search for UserName2	
	When User clicks on Admin Menu item in OrangeHRM Site
	And User enters UserName as "Admin" in OrangeHRM Site Search
	When User clicks on Search in OrangeHRM Site Search
	Then User should find UserName as "Admin" in OrangeHRM Site Search Table
	#And User clicks on Logout
	And User closes the browser
	
	#Scenario: Search for EmployeeName	
	#When User clicks on Admin Menu item in OrangeHRM Site
	#And User enters EmployeeName as "Admin" in OrangeHRM Site Search
	#When User clicks on Search in OrangeHRM Site Search
	#Then User should find EmployeeName as "Admin" in OrangeHRM Site Search Table
	#And User clicks on Logout
	#And User closes the browser