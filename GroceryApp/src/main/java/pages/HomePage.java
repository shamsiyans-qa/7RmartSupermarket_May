package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	

	@FindBy(xpath="//a[@data-toggle='dropdown']")WebElement admin;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/logout']")WebElement logout;
    @FindBy(xpath="//button[@type='submit']")WebElement signinbutton;
	
	
    @FindBy(xpath="//p[text()='Admin Users']/ancestor::div[contains(@class,'small-box')]//a")WebElement adminusersmoreinfo;
    @FindBy(xpath="//p[contains(text(),'Manage News')]/ancestor::div[contains(@class,'small-box')]//a")WebElement managenewsmoreinfo;
    @FindBy(xpath="//p[text()='Manage Category']/ancestor::div[contains(@class,'small-box')]//a")WebElement moreinfomanagecategory;
    @FindBy(xpath="//p[text()='Manage Contact']/ancestor::div[contains(@class,'small-box')]//a")WebElement moreinfobutton;
    @FindBy(xpath = "//p[text()='Manage Footer Text']/ancestor::div[contains(@class,'small-box')]//a")WebElement moreinfo;
	
	public WebDriver driver;
	public HomePage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}
	

	
	public void clickOnAdmin()
	{
		admin.click();
	}
	
	
	
	
	
	
	
	public AdminUsersPage clickOnAdminUsersMoreInfo()
	{
		adminusersmoreinfo.click();
		return new AdminUsersPage(driver);
	}
	
	
	public ManageNewsPage clickOnManageNewsMoreInfo()
	{
		managenewsmoreinfo.click();
		return new ManageNewsPage(driver);
	}
	
	
	
	public ManageCategoryPage clickOnManageCategoryMoreInfoMethod()
	{
		moreinfomanagecategory.click();
		return new ManageCategoryPage(driver);
	}
	
	
	
	
	public ManageContactPage clickOnManageContactMoreInfoMethod()
	{
		moreinfobutton.click();
		return new ManageContactPage(driver);
	}
	
	
	
	public ManageFooterTextPage clickOnManageFooterTextMoreInfoMethod() {
		moreinfo.click();
		return new ManageFooterTextPage(driver);
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public void clickOnLogout()
	{
		
		logout.click();
	}
	
	
	public boolean redirectedToLogin()  //checking the validation 
	{
		return signinbutton.isDisplayed();
		
	}
	
}
