package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;


public class ScreenshotUtility {
	public void getScreenShot(WebDriver driver, String failedTestCase) throws IOException {
		
		
		//Typecasting - convert webdriver to screenshot mode; selenium webdriver cannot take screenshot directly.
		//so we type cast it to take screenshot
		
		TakesScreenshot scrShot = (TakesScreenshot) driver; // TakesScreenshot capture the current situation of the
		  //TakesScreenshot: interface, used to capture the screenshot of failed testcases
		
		
		File screenShot = scrShot.getScreenshotAs(OutputType.FILE);  //getScreenshotAs : method is providing by TakeScreenshot interface : for capture the screenshot
		//this takes the screenshot and stores the screenshot in the temporary file
		
		
		String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date()); //for getting current date and time format : for easy identification of the screenshots
		File f1 = new File(System.getProperty("user.dir") + "//outputScreenShot"); // outputScreenShot"-the screenshot
		//folder for storing the failed test cases : outputScreenShot					//Date : Class													//// is generated in this folder ie
																					// the loctn only
	
		
		
		if (!f1.exists()) {
			f1.mkdirs(); // if directory not exists,makedirectory  or create a folder if it does not exist
			//mkdirs = make directory ;if folder not exists, we are again creating a folder for storing the failed test cases
		}
		
		String destination = System.getProperty("user.dir") + "//outputScreenShot//" + failedTestCase + timeStamp
				+ ".png";  //decide final screenshot path
		
		//screenshot was temporary and now it is moved to final/permanent folder
		File finalDestination = new File(destination);   //passing temporary variable to final destination
		FileHandler.copy(screenShot, finalDestination); // FileHandler-class :: copy an moving from one location to final location 
	}       //copy screenshot to final location 
	        //screenshot was temporarily stored and now it is stored permanently in the folder 
	
}
