package TestExtent;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {

	
	
public static ExtentReports extent;
	
	public static ExtentReports getextentExtentReport()
	
	{
		ExtentSparkReporter Report=new ExtentSparkReporter("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\ExtentReport\\24-03-2026.png");
		extent = new ExtentReports();
		extent.attachReporter(Report);
		
		
		return extent;
		
	}
	
		
		
		
		
		
	
}
