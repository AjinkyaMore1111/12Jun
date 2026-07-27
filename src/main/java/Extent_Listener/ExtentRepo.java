package Extent_Listener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentRepo {
	
	public static ExtentReports extent;
	
	public static ExtentReports getExtentReports()
	{
		ExtentSparkReporter Report=new ExtentSparkReporter("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\ExtentReport\\30Test.html");
		extent=new ExtentReports();
		extent.attachReporter(Report);
		
		
		
		
		
		return extent;
		
	}
	
	
	
}
