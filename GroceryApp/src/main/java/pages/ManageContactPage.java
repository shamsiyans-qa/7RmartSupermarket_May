package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageContactPage  {

	
	//@FindBy(xpath="//p[text()='Manage Contact']/ancestor::div[contains(@class,'small-box')]//a")WebElement moreinfobutton;
	@FindBy(xpath="//i[contains(@class,'fa-edit')]")WebElement actionbutton;
	@FindBy(xpath="//input[@id='phone']")WebElement phonefield;
	@FindBy(xpath="//input[@id='email']")WebElement emailfield;
	@FindBy(xpath="//textarea[@placeholder='Enter the Address']")WebElement addressfield;
	@FindBy(xpath="//textarea[@placeholder='Enter Delivery Time']")WebElement deliverytime;
	@FindBy(xpath="//input[@id='del_limit']")WebElement deliverychargelimit;
	
	@FindBy(xpath="//button[@name='Update']")WebElement update;
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]")WebElement alertmessage;
	
	
	
	public WebDriver driver;
	public ManageContactPage(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
		
	}
	
	/*public void clickOnManageContactMoreInfoMethod()
	{
		moreinfobutton.click();
	} */
	
	public ManageContactPage actionButtonMethod()
	{
		actionbutton.click();
		return this;
	}
	
	public ManageContactPage phoneFieldMethod(String phoneNumberValue)
	{
		phonefield.clear();
		phonefield.sendKeys(phoneNumberValue);
		return this;
	}
	
	public ManageContactPage emailFieldMethod(String emailValue)
	{
		emailfield.clear();
		emailfield.sendKeys(emailValue);
		return this;
	}
	
	public ManageContactPage addressFieldMethod(String addressValue)
	{
		addressfield.clear();
		addressfield.sendKeys(addressValue);
		return this;
	}
	
	public ManageContactPage deliveryTimeMethod(String deliveryTimeValue)
	{
		deliverytime.clear();
		deliverytime.sendKeys(deliveryTimeValue);
		return this;
	}
	
	public ManageContactPage deliveryChargeLimitMethod(String deliveryChargeLimitValue)
	{
		deliverychargelimit.clear();
		deliverychargelimit.sendKeys(deliveryChargeLimitValue);
		return this;
	}
	
	public ManageContactPage updateMethod()
	{
		update.click();
		return this;
	}
	
	public boolean alertMessageMethod()
	{
		return alertmessage.isDisplayed();
	}
}
