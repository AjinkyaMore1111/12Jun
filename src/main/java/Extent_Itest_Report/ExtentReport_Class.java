	package Extent_Itest_Report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import ExtentList.Extent;
import TestExtent.ExtentReport;

public class ExtentReport_Class {
	
public static ExtentReports extent;

public static ExtentReports getExtentReports()
{
	ExtentSparkReporter Report=new ExtentSparkReporter("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\ExtentReport\\29-04-2026.html");
	extent=new ExtentReports();
	extent.attachReporter(Report);
	
	
	
	return extent;
	
}






}
