package utilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	//always should be rich in webElements and methods
	  //for helping page class ; it is a helper class

		public void selectByVisibleTextMethod(WebElement usertypedropdown,String text)  
		//user define method not the dropdown method
		//this method can be accessed in all the classes in a package
		//WebElement elementName,String visibleText) is given general form ,so that it can be accessed in all the class
		 
		{
			Select select = new Select(usertypedropdown);
			select.selectByVisibleText(text);//which can be accessed in all the Test class
		}

		
			
		}

	
		

		

