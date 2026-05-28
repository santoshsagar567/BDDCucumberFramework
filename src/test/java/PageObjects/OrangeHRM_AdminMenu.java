package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrangeHRM_AdminMenu {
	
	WebDriver driver;
	
	public OrangeHRM_AdminMenu(WebDriver rDriver) {
		driver = rDriver;
		PageFactory.initElements(rDriver, this);
	}
	
	
	@FindBy(xpath="//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@class='oxd-input oxd-input--active']") 
	 WebElement username;
	
	@FindBy(xpath="//button[@type='submit']")
	 WebElement searchBtn;
	
	
	public void enterUserName(String name) {
		//username.clear();
		username.sendKeys(name);
	}
	
	
	public void clicksearchBtn() throws InterruptedException {
		searchBtn.click();
		Thread.sleep(3000); //synchronisation issue - as the search results are taking some time to load
	}
	
	//(//div[@role='cell'])[2]  //div[@class='oxd-table-card']//div[2]
	//@FindBy(xpath="//div[@class='oxd-table-card']//div[2]") 
	@FindBy(xpath = "//div[@class='oxd-table-card']//div[2] | (//div[@role='cell'])[2]") 
	WebElement getusername;
	
	public String getsearchUserName() {
		return getusername.getText();
	}
	

}
