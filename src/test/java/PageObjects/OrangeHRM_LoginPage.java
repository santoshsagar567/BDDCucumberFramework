package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrangeHRM_LoginPage {
	
	WebDriver driver;
	
	public OrangeHRM_LoginPage(WebDriver rDriver) {
		driver = rDriver;
		PageFactory.initElements(rDriver, this);
	}
	
	
	@FindBy(name="username")
	 WebElement username;
	@FindBy(name="password")
	 WebElement password;
	@FindBy(xpath="//button[@type='submit']")
	 WebElement loginBtn;
	
	@FindBy(linkText= "Logout")
	 WebElement logOut;
	
	public void enterUserName(String name) {
		username.clear();
		username.sendKeys(name);
	}
	
	public void enterPassword(String pswd) {
		password.clear();
		password.sendKeys(pswd);
	}
	
	public void clickLoginBtn() {
		loginBtn.click();
	}
	
	public void clickOnLogOut() {
		logOut.click();
	}
	
	//oxd-text oxd-text--span oxd-main-menu-item--name
	@FindBy(xpath= "//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name']")
	 WebElement AdminMenuItem;
	
	public void clickonAdminMenu() {
		AdminMenuItem.click();
	}
	

}
