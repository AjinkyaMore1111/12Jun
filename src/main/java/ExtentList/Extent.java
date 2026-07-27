package ExtentList;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Extent_Itest_Report.ExtentReport_Class;

public class Extent {
	
	
	public static ExtentReports extent;
	public static ExtentReports getExtentReports()
	{
		ExtentSparkReporter Report=new ExtentSparkReporter("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\ExtentReport\\09-04-2026.htmml");
		extent=new ExtentReports();
		extent.attachReporter(Report);
		
		
		return extent;
		
	}
	
	
	
	}


