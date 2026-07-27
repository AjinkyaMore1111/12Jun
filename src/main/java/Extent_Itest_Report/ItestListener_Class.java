package Extent_Itest_Report;



import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;

import ExtentList.Extent;
import TestExtent.ExtentReport;

public class ItestListener_Class implements ITestListener {

	ExtentReports extent=ExtentReport_Class.getExtentReports();
	ExtentTest Test;
	
	public void onTestStart(ITestResult result)
	{
	Test=extent.createTest(result.getName());
	}
	
	public void onTestSuccess(ITestResult result)
	{
		Test.log(Status.PASS,"Test case Passed");
	}
	
	public void onTestSkipped(ITestResult result)
	{
		Test.log(Status.SKIP,"Test Case Skipped");
	}
	
	public void onTestFailure(ITestResult result)
	{
		Test.log(Status.FAIL, "Test Case Failure");
	}
	
	public void onFinish(org.testng.ITestContext context)
	{
		extent.flush();
	}
	
	
	
	
}
