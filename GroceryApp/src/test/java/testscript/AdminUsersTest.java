package testscript;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.AdminUsersPage;
import pages.HomePage;
import utilities.FakerUtility;

public class AdminUsersTest extends BaseClass {
	
	HomePage homepage;
	AdminUsersPage adminuserspage;
	@Test(description ="TestCase for validating the success message is displayed on giving the username,password,usertype ",retryAnalyzer = retry.Retry.class)
	public void managingAdminUserPage()
	{
		//String userNameValue = "Shamsiya";
		//String passwordValue = "S@123";
		
		//String userNameValue = ExcelUtility.getStringData(1, 0, "adminuserpage"); //here we are passing string values thats why we use getStringData method; if we are passing integer values, then we will use the method - getIntegerData
		//String passwordValue = ExcelUtility.getStringData(1, 1, "adminuserpage");
		//String userTypeValue = ExcelUtility.getStringData(1, 2, "adminuserpage");
		
		FakerUtility fakerutility = new FakerUtility();
		String userNameValue = fakerutility.generateUsername();
		String passwordValue = fakerutility.generatePassword();
		
		
		
	    //AdminUsersPage adminuserspage = new AdminUsersPage(driver);
		adminuserspage = homepage.clickOnAdminUsersMoreInfo();
	    adminuserspage.newButtonMethod().userNameMethod(userNameValue).passwordMethod(passwordValue).usertypeDropdown().saveButton();
	    //adminuserspage.userNameMethod(userNameValue);
	    //adminuserspage.passwordMethod(passwordValue);
	    //adminuserspage.usertypeDropdown();
	    //adminuserspage.saveButton();
	    
		boolean alertPopup = adminuserspage.alertMethod();
	    Assert.assertTrue(alertPopup);
		
		
		
	}

}
