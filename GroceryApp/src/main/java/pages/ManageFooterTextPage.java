package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageFooterTextPage {

	//@FindBy(xpath = "//p[text()='Manage Footer Text']/ancestor::div[contains(@class,'small-box')]//a")WebElement moreinfo;
	@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/Footertext/edit?edit=1' and contains(@class,'btn-primary')]")WebElement actionbutton;
	@FindBy(xpath = "//textarea[@placeholder='Enter the Address']")WebElement addressfield;
	@FindBy(xpath = "//input[@id='email']")WebElement emailfield;
	@FindBy(xpath = "//input[@id='phone']")WebElement phonefield;
	@FindBy(xpath = "//button[@name='Update']")WebElement updatebutton;

	@FindBy(xpath = "//div[contains(@class,'alert-dismissible')]")WebElement alertmessage;

	
	
	public WebDriver driver;

	public ManageFooterTextPage(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
		
	}

	/* public void clickOnManageFooterTextMoreInfoMethod() {
		moreinfo.click();
	} */

	public ManageFooterTextPage actionButtonMethod() {
		actionbutton.click();
		return this;
	}

	public ManageFooterTextPage addressFieldMethod(String addressValue) {
		addressfield.clear();
		addressfield.sendKeys(addressValue);
		return this;
	}

	public ManageFooterTextPage emailFieldMethod(String emailValue) {
		emailfield.clear();
		emailfield.sendKeys(emailValue);
		return this;
	}

	public ManageFooterTextPage phoneFieldMethod(String phoneNumberValue) {
		phonefield.clear();
		phonefield.sendKeys(phoneNumberValue);
		return this;
	}

	public ManageFooterTextPage updateButtonMethod() {
		updatebutton.click();
		return this;
	}

	public boolean alertMessageMethod() {
		return alertmessage.isDisplayed();	

	}

}
