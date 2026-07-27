package ExtentListData;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import ExtentList.Extent;

public class ExtentRepo {
	
	public static ExtentReports extent;
	
	public static ExtentReports getextenExtentReports()
	{
		ExtentSparkReporter Report=new ExtentSparkReporter("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\ExtentReport\\26-03-2026.png");
		extent =new ExtentReports();
		extent.attachReporter(Report);
		
		
		
		
		
		return extent;
	}
	
	
	
	}
	
	
	
	
	


