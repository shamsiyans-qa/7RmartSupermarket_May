package testscript;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constant.Constant;
import utilities.ScreenshotUtility;
import utilities.WaitUtility;


public class BaseClass {
	
	public WebDriver driver;
	
	public Properties properties; //object
	
	@Parameters("browser")
	@BeforeMethod(alwaysRun = true)   //to go inside the method we can add(alwaysRun=true) this has added to went inside the method
	public void browserInitialisation(String browser)throws Exception
	{
		
		try {
			
			properties = new Properties();
			FileInputStream fileinputstream = new FileInputStream(Constant.CONFIGFILE);
			properties.load(fileinputstream); //load is the method inside the Properties class
		}
		
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		if(browser.equalsIgnoreCase("Chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
		}
		


	else if(browser.equalsIgnoreCase("edge"))
	{
		driver = new EdgeDriver();
	}
	else
	{
		throw new Exception("Invalid Browser");
	}	
		//driver.get("https://groceryapp.uniqassosiates.com/admin");
		driver.get(properties.getProperty("url")); //Launching the url from config.properties
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(WaitUtility.IMPLICITWAIT));
		
		
		driver.manage().window().maximize();       //for maximizing the window
	}
		
	
   @AfterMethod(alwaysRun = true)
   public void browserQuit(ITestResult iTestResult) throws IOException {  //ITestResult (testNg provides interface) : interface : status will be get
		if (iTestResult.getStatus() == ITestResult.FAILURE) { //getStatus is a method inside the ITestResult
			
			ScreenshotUtility scrShot = new ScreenshotUtility(); // if, status is failure, then only it will capture the screenshot
			scrShot.getScreenShot(driver, iTestResult.getName()); //getName : method inside ITestResult interface -which takes the screenshot of failed testcases
		} //getName : it will get the name of the failed testcases ;it will passes to the getScreenshot method
		//calling after executing all the tests 

	}
	}	

	