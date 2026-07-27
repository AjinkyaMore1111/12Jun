package ExtentPackage;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Extent {
	
	
	public static ExtentReports extent;
	
	public static ExtentReports getExtentReports()
	{
		ExtentSparkReporter Report=new ExtentSparkReporter("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\ExtentReport\\18-3-2025.html");
		extent=new ExtentReports();
		extent.attachReporter(Report);
		
		
		
		return extent;
	}

}
