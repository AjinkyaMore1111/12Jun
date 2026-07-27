package ExtentPlusItest.ExtentListerner;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

public static ExtentReports extent;
 
public static ExtentReports getextentReports()
{
	ExtentSparkReporter Report=new ExtentSparkReporter("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\ExtentReport\\Report.html");
	extent=new ExtentReports();
	extent.attachReporter(Report);
	extent.setSystemInfo("Tester", "Ajinkya More");
	extent.setSystemInfo("OS", "Windows 11");
	extent.setSystemInfo("Browser", "Chrome");
	extent.setSystemInfo("Environment", "QA");
	
	
	
	
	return extent;
	
}
	
	
	
	
	    
}




/*public static ExtentReports extent;

public static ExtentReports getExtentReports() {

    ExtentSparkReporter spark = new ExtentSparkReporter("C:\\Automation_Data\\Report\\Report.html");
    extent = new ExtentReports();
    extent.attachReporter(spark);

    return extent;*/