package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import constant.Constant;
import utilities.FileUploadUtility;

public class ManageCategoryPage {
	
	//@FindBy(xpath="//p[text()='Manage Category']/ancestor::div[contains(@class,'small-box')]//a")WebElement moreinfomanagecategory;
	@FindBy(xpath="//a[@onclick='click_button(1)']")WebElement newbutton;
	@FindBy(xpath="//input[@id='category']")WebElement categoryfield;
	@FindBy(xpath="//li[@id='134-selectable']")WebElement discountclick;
	@FindBy(xpath="//input[@id='main_img']")WebElement choosefilebutton;
	@FindBy(xpath="//button[@type='submit']")WebElement savebutton;
	
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]")WebElement alertmessage;

	
	public WebDriver driver;
	public ManageCategoryPage(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
	}

	/*public void clickOnManageCategoryMoreInfoMethod()
	{
		moreinfomanagecategory.click();
	} */
	
	
	public ManageCategoryPage clickOnNewButton()
	{
		newbutton.click();
		return this;
	}
	
	
	public ManageCategoryPage categoryMethod(String categoryValue)
	{
		categoryfield.sendKeys(categoryValue);
		return this;
	}
	
	public ManageCategoryPage discountClickMethod()
	{
		discountclick.click();
		return this;
	}
	
	
	public ManageCategoryPage chooseFileMethod()
	{
		choosefilebutton.click();
		
		FileUploadUtility fileuploadutility = new FileUploadUtility();
		fileuploadutility.fileUploadUsingSendkeys(choosefilebutton, Constant.APPLEIMAGE);
		return this;
	}
	
	
	public ManageCategoryPage saveButtonMethod()
	{
		savebutton.click();
		return this;
	}
	
	
	public boolean alertMessageMethod()
	{
		return alertmessage.isDisplayed() ;
		
	}
	
	

	
	
	
}
