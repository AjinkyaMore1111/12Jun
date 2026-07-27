package Extent31_03_2026;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentClassTest {
	
	public static ExtentReports extent;
	
	
	public static ExtentReports getExtentReports()
	{
		
		ExtentSparkReporter Report=new ExtentSparkReporter("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\ExtentReport\\31_03_2026.html");
        extent =new ExtentReports();
        extent.attachReporter(Report);
		
		
		return extent;
	}

}
