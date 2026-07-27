package Extent06_04;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;



public class Extent_List {
	
	
	
	public static ExtentReports extent;
	
	
	public static ExtentReports getExtentReports()
	{
		ExtentSparkReporter Report=new ExtentSparkReporter("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\ExtentReport\\06-04-2026.html");
		extent=new ExtentReports();
		extent.attachReporter(Report);
		
		return extent;
	}
	

}
