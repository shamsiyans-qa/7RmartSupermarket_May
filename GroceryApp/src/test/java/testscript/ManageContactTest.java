package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.ManageContactPage;
import utilities.ExcelUtility;

public class ManageContactTest extends BaseClass {

	HomePage homepage;
	ManageContactPage managecontactpage;
	
	@Test(description="Validating whether the user can able to manage the contacts")
	public void manageContactInfo() throws IOException
	{
		/*String phoneNumberValue = "9745309347";
		String emailValue = "shamsiyasaleem1998@gmail.com";
		String addressValue = "Nambipunnilath";
		String deliveryTimeValue = "11Am";
		String deliveryChargeLimitValue = "100Rs"; */
		
		
		String phoneNumberValue = ExcelUtility.getStringData(1, 0, "managecontact");
		String emailValue = ExcelUtility.getStringData(1, 1, "managecontact");
		String addressValue = ExcelUtility.getStringData(1, 2, "managecontact");
		String deliveryTimeValue = ExcelUtility.getStringData(1, 3, "managecontact");
		String deliveryChargeLimitValue = ExcelUtility.getStringData(1, 4, "managecontact");
		
		
		
		//ManageContactPage managecontactpage = new ManageContactPage(driver);
		managecontactpage = homepage.clickOnManageContactMoreInfoMethod();
		managecontactpage.actionButtonMethod().phoneFieldMethod(phoneNumberValue).emailFieldMethod(emailValue).addressFieldMethod(addressValue).deliveryTimeMethod(deliveryTimeValue).deliveryChargeLimitMethod(deliveryChargeLimitValue).updateMethod();
		//managecontactpage.phoneFieldMethod(phoneNumberValue);
		//managecontactpage.emailFieldMethod(emailValue);
		//managecontactpage.addressFieldMethod(addressValue);
		//managecontactpage.deliveryTimeMethod(deliveryTimeValue);
		//managecontactpage.deliveryChargeLimitMethod(deliveryChargeLimitValue);
		//managecontactpage.updateMethod();
		
		managecontactpage.alertMessageMethod();
		
		boolean alertPopup = managecontactpage.alertMessageMethod();
		Assert.assertTrue(alertPopup);
		
	
		
	}

}
