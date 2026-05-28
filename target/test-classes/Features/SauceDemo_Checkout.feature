Feature: SauceDemo Product Checkout
  As a registered user of the Swag Labs e-commerce site
  I want to be able to add products to my shopping cart and complete the checkout process
  So that I can successfully purchase my desired items 

Scenario: Successful end-to-end product checkout 

	Given User launches browser
	When User opens SauceDemo URL "https://www.saucedemo.com/"
	And User enters UserName as "standard_user" and Password as "secret_sauce"
	And User clicks on Login
	Then Page Title should be "Swag Labs"
			
	And User search for a product "Sauce Labs Bolt T-Shirt"
	And User adds the product "Sauce Labs Bolt T-Shirt" to the cart
    And User navigates to the shopping cart page
    Then The cart should display exactly "1" item containing "Sauce Labs Bolt T-Shirt"
    
    When User proceeds to the checkout step one page
    And User fills out the shipping information with "Santosh", "Sagar", and "700315"
    And User clicks the continue button to proceed to checkout overview
    Then User should see the checkout overview page with the correct item summary
    
    When User clicks the finish button to complete the purchase
    Then The checkout complete page should display the confirmation message "Thank you for your order!"
    And User closes the browser