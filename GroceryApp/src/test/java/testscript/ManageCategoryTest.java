package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.ManageCategoryPage;
import utilities.ExcelUtility;

public class ManageCategoryTest extends BaseClass{
	
	HomePage homepage;
	ManageCategoryPage managecategory;
	
	@Test(description="Validating user can able to upload the image and manage the category")
	public void uploaddingAnImageandVerifyTheSuccessMessage() throws IOException
	{
     
		//String categoryValue = "Fruits";
		String categoryValue = ExcelUtility.getStringData(1, 0, "managecategory");
		
		//ManageCategoryPage managecategorypage = new ManageCategoryPage(driver);
		
		managecategory = homepage.clickOnManageCategoryMoreInfoMethod();
				
	     managecategory.clickOnNewButton().categoryMethod(categoryValue).discountClickMethod().chooseFileMethod().saveButtonMethod();
		//managecategorypage.categoryMethod(categoryValue).
		//managecategorypage.discountClickMethod();
		//managecategorypage.chooseFileMethod();
		//managecategorypage.saveButtonMethod();
		
		boolean alertPopup = managecategory.alertMessageMethod();
		Assert.assertTrue(alertPopup);
		
		
	}
		
}
