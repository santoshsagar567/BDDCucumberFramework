package StepDefinition;

import org.apache.commons.io.FileUtils;

import org.apache.logging.log4j.LogManager;
//import org.junit.jupiter.api.Assertions;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

import PageObjects.OrangeHRM_AdminMenu;
import PageObjects.OrangeHRM_LoginPage;
import PageObjects.SauceDemo_CheckoutPage;
import PageObjects.SauceDemo_LoginPage;
import PageObjects.SauceDemo_ProductPage;
import PageObjects.SauceDemo_ShopCartPage;
import PageObjects.nopcommerce_LoginPage;
import Utilities.ReadConfig;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StepDef extends BaseClass {
	
	public static WebDriver driver;
	public static ChromeOptions options;

	public SauceDemo_LoginPage loginPg;
	public SauceDemo_ProductPage productPg;
	public SauceDemo_ShopCartPage shopcartPg;
	public SauceDemo_CheckoutPage checkoutPg;
	
	OrangeHRM_LoginPage OHRM_loginPg;
	OrangeHRM_AdminMenu OHRM_adminMenuPg;
	
	
	/******** Common to All Features StepDefs *********/
	
    @Before
    public void setup() {
 
    	 options = new ChromeOptions();
    	HashMap<String, Object> prefs = new HashMap<>();

    	// 1. Turn off the regular "Save password" popups
    	prefs.put("credentials_enable_service", false);
    	prefs.put("profile.password_manager_enabled", false);

    	// 2. Turn off the "Change your password" security warning popup
    	prefs.put("profile.password_manager_leak_detection", false);
    	options.setExperimentalOption("prefs", prefs);
    	
    	//Logging - initialise logger
    	log = LogManager.getLogger("StepDef");
    	
    	//Read Config.properties - initialise readConfig
    	readConfig = new ReadConfig();
    }
    
    @AfterStep
    public void captureScreenshotAfterStep(Scenario scn) throws IOException {
    	
    	try {
            if (driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);

                // Attaches to Cucumber HTML report + Extent Reports
                scn.attach(screenshot, "image/png", scn.getName());
            }
        } catch (Exception e) {
            System.err.println("Screenshot failed: " + e.getMessage());
        }
    	
		/*if (scn.isFailed() == true) {
			Date currentdate = new Date();

			// System.out.println(currentdate);

			String ScreenshotFileName = "Test_" + currentdate.toString().replace(" ", "_").replace(":", "_");
			// System.out.println(ScreenshotFileName);

			TakesScreenshot ts = ((TakesScreenshot) driver);
			File ScreenshotFile = ts.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(ScreenshotFile, new File(".//target//screenshots//" + ScreenshotFileName + ".png"));
		} */
    } 
	
    
    @Given("User launches browser")
	public void user_launches_browser() {
		
    	String browser_choice = readConfig.getBrowser();
    	
    	switch(browser_choice.toLowerCase()){
    		
    	case "firefox":
    		driver = null;
    		log.error("[Error] Firefox is not installed. Please choose another browser. Exiting...");
    		System.exit(0);
    		break;
    	case "chrome":	
    		WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver(options);
    		break;
    	case "edge":	
    		WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
    		break;
    	default:	
    		driver = null;
    		log.error("[Error] Invalid Choice.");
    		System.exit(0);
    		break;
    	}
        
        driver.manage().window().maximize();
        
        // Apply global implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    
	    loginPg = new SauceDemo_LoginPage(driver);
	    productPg = new SauceDemo_ProductPage(driver);
	    shopcartPg = new SauceDemo_ShopCartPage(driver);
	    checkoutPg = new SauceDemo_CheckoutPage(driver);
	    
	    OHRM_loginPg = new OrangeHRM_LoginPage(driver);
	    OHRM_adminMenuPg = new OrangeHRM_AdminMenu(driver);
    }    
	
	@Given("User launches Chrome browser")
	public void user_launches_chrome_browser() {
		
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        
        // Apply global implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    
	    loginPg = new SauceDemo_LoginPage(driver);
	    productPg = new SauceDemo_ProductPage(driver);
	    shopcartPg = new SauceDemo_ShopCartPage(driver);
	    checkoutPg = new SauceDemo_CheckoutPage(driver);
	    
	    OHRM_loginPg = new OrangeHRM_LoginPage(driver);
	    OHRM_adminMenuPg = new OrangeHRM_AdminMenu(driver);
	    
	} 
	
	@Then("Page Title should be {string}")
	public void page_title_should_be(String Expected_PageTitle) {
	    String Actual_PageTitle = driver.getTitle();
	    log.info("Actual Page Title: "+Actual_PageTitle);
	    log.info("Expected Page Title: "+Expected_PageTitle);
	    if(Actual_PageTitle.equals(Expected_PageTitle)) {
	    	Assert.assertTrue(true);
	    	log.info("Test Passed: Page Title matched!");
	    }
	    else {
	    	Assert.assertTrue(false);
	    	log.warn("Test Failed: Page Title doesnot match!");
	    }
	} 
	
	@Then("User closes the browser")
	public void close_browser() {
	    driver.quit();
	} 

	
	/******** Sauce Demo StepDefs *********/
	
	
	@When("User opens SauceDemo URL {string}")
	public void user_opens_url(String url) {
		
		driver.get(url);
	}

	
	@When("User enters UserName as {string} and Password as {string}")
	public void user_enters_username_as_and_password_as(String username, String password) {
	    
		loginPg.enterUserName(username);
		log.info("UserName Entered: "+username);
		loginPg.enterPassword(password);
		log.info("Password Entered: "+password);
	}

	@When("User clicks on Login")
	public void click_on_login() {
	    loginPg.clickLoginBtn();
	}

	private String SauceDemo_selectedProductName; 
	
	@And("User search for a product {string}")
	public void search_for_a_product(String Product_Name) {
		//this.ProductName = Product_Name;
		productPg.getProductLink(Product_Name);
		productPg.clickonProduct(Product_Name);
		log.info("Searching for Product: "+Product_Name);
		
	}
	
	@When("User adds the product {string} to the cart")
	public void user_adds_the_product_to_the_cart(String Product_Name) {
	    productPg.clickonAddToCart(Product_Name);
	    log.info(Product_Name+" - added to Cart");
	}

	@When("User navigates to the shopping cart page")
	public void user_navigates_to_the_shopping_cart_page() {
		shopcartPg.clickonShoppingCart();
	}

	@Then("The cart should display exactly {string} item containing {string}")
	public void the_cart_should_display_exactly_item_containing(String expectedItemCount, String expectedItemName) {
		String actualItemCount = shopcartPg.verifyShoppingCartItemCount();
		String actualItemName = shopcartPg.verifyShoppingCartItemName();
		
		if(actualItemCount.equals(expectedItemCount) && actualItemName.equals(expectedItemName) ) {
	    	Assert.assertTrue(true);
	    	log.info("Test Passed: Product Name in Cart matched!");
	    	this.SauceDemo_selectedProductName = expectedItemName;
	    }
	    else {
	    	Assert.assertTrue(false);
	    	log.warn("Test Failed: Product Name in Cart doesnot match!");
	    }
	    
	}

	@When("User proceeds to the checkout step one page")
	public void user_proceeds_to_the_checkout_step_one_page() {
		shopcartPg.clickonCheckout();
	}

	@When("User fills out the shipping information with {string}, {string}, and {string}")
	public void user_fills_out_the_shipping_information_with_and(String fname, String lname, String zip) {
	    checkoutPg.enterFirstName(fname);
	    log.info("Entered First Name : "+fname);
	    checkoutPg.enterLastName(lname);
	    log.info("Entered Last Name : "+lname);
	    checkoutPg.enterPostalCode(zip);
	    log.info("Entered Postal Code : "+zip);
	}

	@When("User clicks the continue button to proceed to checkout overview")
	public void user_clicks_the_continue_button_to_proceed_to_checkout_overview() {
		checkoutPg.clickcontinueBtn();
	}

	@Then("User should see the checkout overview page with the correct item summary")
	public void user_should_see_the_checkout_overview_page_with_the_correct_item_summary() {
		
		// 1. Verify the user is on the correct page by checking the header title text
	    String pageTitle = checkoutPg.getOverviewPageTitle();
	    Assert.assertEquals(pageTitle, "Checkout: Overview");
	    log.info("Test Passed: Checkout page Title verified!");

	    // 2. Validate the correct item is being purchased
	    String actualItemName = checkoutPg.verifyCheckoutItemName();
	    Assert.assertEquals(actualItemName, this.SauceDemo_selectedProductName);
	    log.info("Test Passed: Product Name in Checkout page matched!");

	    // 3. Validate payment details and price summaries are visible
	    Assert.assertTrue(checkoutPg.isPaymentInfoDisplayed(), "Payment info missing!");
	    log.info("Test Passed: Payment Info Displayed in Checkout page.");
	    Assert.assertTrue(checkoutPg.isPriceTotalDisplayed(), "Price summary missing!");
	    log.info("Test Passed: Price Summary Displayed in Checkout page.");
	}

	@When("User clicks the finish button to complete the purchase")
	public void user_clicks_the_finish_button_to_complete_the_purchase() {
		checkoutPg.clickfinishBtn();
	}

	@Then("The checkout complete page should display the confirmation message {string}")
	public void the_checkout_complete_page_should_display_the_confirmation_message(String Expected_CheckoutMsg) {
		String Actual_CheckoutMsg = checkoutPg.getProductCheckoutMessage();
	    if(Actual_CheckoutMsg.equals(Expected_CheckoutMsg)) {
	    	Assert.assertTrue(true);
	    	log.info("Test Passed: Order confirmation message Displayed!");
	    }
	    else {
	    	Assert.assertTrue(false);
	    	log.warn("Test Failed: Order confirmation message not Displayed!");
	    }
	}
	
	
	/******** OrangeHRM StepDefs *********/
	

	@When("User opens OrangeHRM URL {string}")
	public void user_opens_OrangeHRM_url(String url) {
		
		driver.get(url);
	}

	
	@When("User enters UserName as {string} and Password as {string} in OrangeHRM Site")
	public void user_enters_username_as_and_password_as_in_OrangeHRM_Site(String username, String password) {
	    
		OHRM_loginPg.enterUserName(username);
		OHRM_loginPg.enterPassword(password);
		
	}

	@When("User clicks on Login in OrangeHRM Site")
	public void click_on_login_in_OrangeHRM_Site() {
		OHRM_loginPg.clickLoginBtn();
	}
	
	
	@When("User clicks on Admin Menu item in OrangeHRM Site")
	public void user_clicks_on_admin_menu_item_in_orange_hrm_site() {
		OHRM_loginPg.clickonAdminMenu();
	}

	@When("User enters UserName as {string} in OrangeHRM Site Search")
	public void user_enters_user_name_as_in_orange_hrm_site_search(String searchUserName) {
		OHRM_adminMenuPg.enterUserName(searchUserName);
	}

	@When("User clicks on Search in OrangeHRM Site Search")
	public void user_clicks_on_search_in_orange_hrm_site_search() throws InterruptedException {
		OHRM_adminMenuPg.clicksearchBtn();
	}

	@Then("User should find UserName as {string} in OrangeHRM Site Search Table")
	public void user_should_find_user_name_as_in_orange_hrm_site_search_table(String expectedUserName) {
		String actualUserName = OHRM_adminMenuPg.getsearchUserName();
		log.info("Fetched UserName : "+actualUserName);
		log.info("Expected UserName : "+expectedUserName);
		if(actualUserName.equals(expectedUserName)) {
	    	Assert.assertTrue(true);
	    	log.info("Test Passed: Expected & Fetched UserName matched!");
	    }
	    else {
	    	Assert.assertTrue(false);
	    	log.warn("Test Failed: Expected & Fetched UserName doesnot match!");
	    }
		
	}
	
	@When("User enters EmployeeName as {string} in OrangeHRM Site Search")
	public void user_enters_employee_name_as_in_orange_hrm_site_search(String string) {
	    // Write code here that turns the phrase above into concrete actions
	    
	}

	@Then("User should find EmployeeName as {string} in OrangeHRM Site Search Table")
	public void user_should_find_employee_name_as_in_orange_hrm_site_search_table(String string) {
	    // Write code here that turns the phrase above into concrete actions
	   
	}

	
	@And("User clicks on Logout")
	public void click_on_logout() {
		OHRM_loginPg.clickOnLogOut();
	}






}
