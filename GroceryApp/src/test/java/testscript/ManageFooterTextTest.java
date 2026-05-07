package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.ManageFooterTextPage;
import utilities.ExcelUtility;



public class ManageFooterTextTest extends BaseClass{

	HomePage homepage;
	ManageFooterTextPage managefootertextpage;
	@Test(description="Validating whether the user can able to manage the footer text")
	public void validatingTheFooterTextInformationsAndCheckingTheAlertIsDisplayed() throws IOException
	{
		
		/*String addressValue = "NambiPunnilath";
		String emailValue = "shamsiyasaleem1998@gmail.com";
		String phoneNumberValue = "9745309347"; */
		
		
		String addressValue = ExcelUtility.getStringData(1, 0, "footertext");
		String emailValue = ExcelUtility.getStringData(1, 1, "footertext");
		String phoneNumberValue = ExcelUtility.getStringData(1, 2, "footertext");
		
		
		//ManageFooterTextPage managefootertextpage = new ManageFooterTextPage(driver);
		managefootertextpage = homepage.clickOnManageFooterTextMoreInfoMethod();
		managefootertextpage.actionButtonMethod().addressFieldMethod(addressValue).emailFieldMethod(emailValue).phoneFieldMethod(phoneNumberValue).updateButtonMethod();
		//managefootertextpage.addressFieldMethod(addressValue);
		//managefootertextpage.emailFieldMethod(emailValue);
		//managefootertextpage.phoneFieldMethod(phoneNumberValue);
		//managefootertextpage.updateButtonMethod();
		
		boolean alertPopup = managefootertextpage.alertMessageMethod();
		Assert.assertTrue(alertPopup);
		
	}
}
