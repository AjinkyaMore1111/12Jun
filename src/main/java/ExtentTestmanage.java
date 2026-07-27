import com.aventstack.extentreports.ExtentReports;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentTestmanage {
	

	public static ExtentReports extent;
	
	public static ExtentReports getExtentReports()
	{
		ExtentSparkReporter Report=new ExtentSparkReporter("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\ExtentReport\\test.html");
		extent =new ExtentReports();
		extent.attachReporter(Report);
		extent.setSystemInfo("Tester", "Ajinkya More");
		extent.setSystemInfo("OS", "Windows 11");
		extent.setSystemInfo("Browser", "Chrome");
		extent.setSystemInfo("Environment", "QA");
		
		return extent;
	}



}
