package PageObjects;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SauceDemo_LoginPage {
	
	WebDriver driver;
	
	public SauceDemo_LoginPage(WebDriver rDriver) {
		driver = rDriver;
		PageFactory.initElements(rDriver, this);
	}
	
	
	@FindBy(id="user-name")
	 WebElement UserName;
	@FindBy(id="password")
	 WebElement password;
	@FindBy(xpath="//input[@class='submit-button btn_action']")
	 WebElement loginBtn;
	
	
	public void enterUserName(String uname) {
		//email.clear();
		UserName.sendKeys(uname);
	}
	
	public void enterPassword(String pswd) {
		password.sendKeys(pswd);
	}
	
	public void clickLoginBtn() {
		loginBtn.click();
	}
	

}
