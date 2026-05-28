package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class nopcommerce_LoginPage {
	
	WebDriver driver;
	
	public nopcommerce_LoginPage(WebDriver rDriver) {
		driver = rDriver;
		PageFactory.initElements(rDriver, this);
	}
	
	
	@FindBy(id="Email")
	 WebElement email;
	@FindBy(id="Password")
	 WebElement password;
	@FindBy(xpath="//button[@class='button-1 login-button']")
	 WebElement loginBtn;
	
	@FindBy(linkText= "Logout")
	 WebElement logOut;
	
	public void enterEmail(String emailAdd) {
		email.clear();
		email.sendKeys(emailAdd);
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
	
	

}
