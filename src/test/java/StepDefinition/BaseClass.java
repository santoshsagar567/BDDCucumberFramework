package StepDefinition;

import org.apache.logging.log4j.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import PageObjects.SauceDemo_CheckoutPage;
import PageObjects.SauceDemo_LoginPage;
import PageObjects.SauceDemo_ProductPage;
import PageObjects.SauceDemo_ShopCartPage;
import Utilities.ReadConfig;

public class BaseClass {
	
	public static WebDriver driver;
	public static ChromeOptions options;

	//public SauceDemo_LoginPage loginPg;
	//public SauceDemo_ProductPage productPg;
	//public SauceDemo_ShopCartPage shopcartPg;
	//public SauceDemo_CheckoutPage checkoutPg;
	
	public static Logger log;
	
	public static ReadConfig readConfig;
	
	

}
