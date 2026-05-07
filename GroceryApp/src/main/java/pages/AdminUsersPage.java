package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;


public class AdminUsersPage {

	//@FindBy(xpath="//p[text()='Admin Users']/ancestor::div[contains(@class,'small-box')]//a")WebElement adminusersmoreinfo;
	@FindBy(xpath="//a[@onclick='click_button(1)']")WebElement newbutton;
	@FindBy(xpath="//input[@id='username']")WebElement username;
	@FindBy(xpath="//input[@id='password']")WebElement password;
	@FindBy(xpath="//select[@id='user_type']")WebElement usertypedropdown;
	@FindBy(xpath="//button[@name='Create']")WebElement savebutton;
	
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]")WebElement alertMessage;
	
	public WebDriver driver;
	public AdminUsersPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}

	/*public void clickOnAdminUsersMoreInfo()
	{
		adminusersmoreinfo.click();
	} */
	
	public AdminUsersPage newButtonMethod()
	{
		 newbutton.click();
		 return this;
	}
	
	public AdminUsersPage userNameMethod(String userNameValue)
	{
		username.sendKeys(userNameValue);
		return this;
	}
	
	public AdminUsersPage passwordMethod(String passwordValue)
	{
		password.sendKeys(passwordValue);
		return this;
	}
	
	
	public AdminUsersPage usertypeDropdown()
	{
		PageUtility pageutility = new PageUtility ();
		pageutility.selectByVisibleTextMethod(usertypedropdown,"Admin");
		usertypedropdown.click();
		return this;
	}
	
	public AdminUsersPage saveButton()
	{
		savebutton.click();
		return this;
		
	}

	public boolean alertMethod()
	{
		return alertMessage.isDisplayed();
	}
	
	}
	
	


