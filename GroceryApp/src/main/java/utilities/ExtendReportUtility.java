package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendReportUtility {
	//for getting detailed HTML report,we use Extend Report
	
	public static final ExtentReports extentReports = new ExtentReports();

	public synchronized static ExtentReports createExtentReports() 
	{
																		
		ExtentSparkReporter reporter = new ExtentSparkReporter("./extent-reports/extent-report.html"); // Location for specifying where the report wants to generate
		//location for generating the report ./ is the directory
		//extent-reports is the folder name ,
		//extend-report.html : report will generate
																										// THE HTML REP
			//avenstack is providing the ExtendsReports, ExtendSparkReporter,both are classes																							// TO BE
																										// GENERATED,./-directory,extent-reports-folder
		reporter.config().setReportName("7martsupermarket"); // config().setReportName("7RMart Project") 2 methods in
																// ExtentSparkReporter
		extentReports.attachReporter(reporter); // attaching od extend report and extendssparkerep for report generation
		extentReports.setSystemInfo("Organization", "Obsqura"); // org name
		extentReports.setSystemInfo("Name", "Shamsiya");// team membersname
		return extentReports; // createExtentReports() : returns an extent Reports
	}

}
