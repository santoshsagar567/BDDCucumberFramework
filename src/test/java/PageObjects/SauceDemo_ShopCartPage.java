package PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SauceDemo_ShopCartPage {
	
	WebDriver driver;
	
	public SauceDemo_ShopCartPage(WebDriver rDriver) {
		driver = rDriver;
		PageFactory.initElements(rDriver, this);
	}
	
	
	public void clickonShoppingCart() {
		driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
	}
	
	public void clickonCheckout() {
		driver.findElement(By.xpath("//button[@id='checkout']")).click();
	}
	
	private By cartItemNameLocator = By.xpath("//div[@class='inventory_item_name']");
	
	public String verifyShoppingCartItemCount() {
		 List<WebElement> cartItems = driver.findElements(cartItemNameLocator);
		int cartItems_num = cartItems.size();
		return String.valueOf(cartItems_num);
	}	
	
	public String verifyShoppingCartItemName() {
		String itemName = "";
		
		List<WebElement> cartItems = driver.findElements(cartItemNameLocator);
		for(WebElement item: cartItems) {
			 itemName = item.getText();
		}
		
		return itemName;
	}	
}
