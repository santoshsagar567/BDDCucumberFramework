package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SauceDemo_ProductPage {
	
	WebDriver driver;
	
	public SauceDemo_ProductPage(WebDriver rDriver) {
		driver = rDriver;
		PageFactory.initElements(rDriver, this);
	}
	
	
	public WebElement getProductLink(String product) {
	    return driver.findElement(By.linkText(product)); //returns the WebElement of Product
	}
	
	public void clickonProduct(String product) {
	    getProductLink(product).click();
	}
	
	public void clickonAddToCart(String product) {
		driver.findElement(By.xpath("//button[@id='add-to-cart']")).click();
	}
	
}
