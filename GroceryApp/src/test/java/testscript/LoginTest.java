package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends BaseClass {

	HomePage homepage;
	@Test(priority=1,groups={"regression"},description= "Validating the user is able to Login",retryAnalyzer = retry.Retry.class)
	public void verifyTheUserisAbletoLoginUsingValidCredentials() throws IOException
	{
		
		String userNameValue = ExcelUtility.getStringData(1, 0, "loginpage"); //here we are passing string values thats why we use getStringData method; if we are passing integer values, then we will use the method - getIntegerData
		String passwordValue = ExcelUtility.getStringData(1, 1, "loginpage");// here "loginpage" is the name of the sheet, so this has to be given in "" , since it is a string value	
		
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUserName(userNameValue).enterPassword(passwordValue); //passing the values
		//loginpage.enterPassword(passwordValue); //passing the values
		
		homepage = loginpage.clickOnSignIn();
		
		boolean homePage = loginpage.isHomePageDisplayed(); //return value will be sit in homePage
		Assert.assertTrue(homePage,Constant.VALIDCREDENTIALSMSG);  //inside the assetTrue value is false, then the test case will fail
		
	}
	
	
	@Test(priority=2)
	public void validUserNameInvalidPassword() throws IOException
	{
		
		
		String userNameValue = ExcelUtility.getStringData(2, 0, "loginpage");
		String passwordValue = ExcelUtility.getStringData(2, 1,"loginpage");
		
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUserName(userNameValue).enterPassword(passwordValue);
		//loginpage.enterPassword(passwordValue);
		homepage = loginpage.clickOnSignIn();
		boolean alertMessage = loginpage.isAlertMessageDisplayed();
		Assert.assertTrue(alertMessage,Constant.VALIDUSERINVALIDPASSMSG);
	}
	
	
	@Test(priority=3)
	public void invalidUserNameValidPassword() throws IOException
	{
		
		
		String userNameValue = ExcelUtility.getStringData(3, 0, "loginpage");
		String passwordValue = ExcelUtility.getStringData(3, 1, "loginpage");
		
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUserName(userNameValue).enterPassword(passwordValue);
		//loginpage.enterPassword(passwordValue);
		homepage = loginpage.clickOnSignIn();
		boolean alertMessage = loginpage.isAlertMessageDisplayed();
		Assert.assertTrue(alertMessage,Constant.INVALIDUSERVALIDPASSMSG);
	}



	@Test(priority=4)
	public void invalidUserNameInvalidPassword() throws IOException
	{
		
		
		String userNameValue = ExcelUtility.getStringData(4, 0, "loginpage");
		String passwordValue = ExcelUtility.getStringData(4, 1,"loginpage");
		
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUserName(userNameValue).enterPassword(passwordValue);
		//loginpage.enterPassword(passwordValue);
	    homepage = loginpage.clickOnSignIn();
		boolean alertMessage = loginpage.isAlertMessageDisplayed();
		Assert.assertTrue(alertMessage,Constant.INVALIDUSERINVALIDPASSMSG);
	}


}

