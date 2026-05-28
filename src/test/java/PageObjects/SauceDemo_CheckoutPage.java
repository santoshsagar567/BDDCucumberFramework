package PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SauceDemo_CheckoutPage {

	WebDriver driver;

	public SauceDemo_CheckoutPage(WebDriver rDriver) {
		driver = rDriver;
		PageFactory.initElements(rDriver, this);
	}

	@FindBy(id = "first-name")
	WebElement FirstName;
	@FindBy(id = "last-name")
	WebElement LastName;
	@FindBy(id = "postal-code")
	WebElement PostalCode;
	@FindBy(xpath = "//input[@id='continue']")
	WebElement continueBtn;

	@FindBy(xpath = "//button[@id='finish']")
	WebElement finishBtn;

	public void enterFirstName(String firstName) {
		// email.clear();
		FirstName.sendKeys(firstName);
	}

	public void enterLastName(String lastName) {
		LastName.sendKeys(lastName);
	}

	public void enterPostalCode(String postalCode) {
		PostalCode.sendKeys(postalCode);
	}

	public void clickcontinueBtn() {
		continueBtn.click();
	}
	
	private By titleHeader = By.xpath("//span[@class='title']");
	public String getOverviewPageTitle() {
        return driver.findElement(titleHeader).getText();
    }

	private By checkoutItemNameLocator = By.xpath("//div[@class='inventory_item_name']");

	public String verifyShoppingCheckoutItemCount() {
		List<WebElement> checkoutItems = driver.findElements(checkoutItemNameLocator);
		int checkoutItems_num = checkoutItems.size();
		return String.valueOf(checkoutItems_num);
	}

	public String verifyCheckoutItemName() {
		String itemName = "";

		List<WebElement> checkoutItems = driver.findElements(checkoutItemNameLocator);
		for (WebElement item : checkoutItems) {
			itemName = item.getText();
		}

		return itemName;
	}

	private By paymentInfo = By.xpath("//div[text()='Payment Information:']"); 
	//private By paymentInfo = By.xpath("//div[contains(@class,'payment-info-label')]");
	private By totalLabel = By.xpath("//div[contains(@class, 'summary_total_label')]");

	public boolean isPaymentInfoDisplayed() {
		return driver.findElement(paymentInfo).isDisplayed();
	}

	public boolean isPriceTotalDisplayed() {
		return driver.findElement(totalLabel).isDisplayed();
	}

	public void clickfinishBtn() {
		finishBtn.click();
	}

	public String getProductCheckoutMessage() {
		return driver.findElement(By.xpath("//h2[@class='complete-header']")).getText(); // returns the text of Product
																							// Checkout Message
	}

}
