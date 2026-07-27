package ExtentList;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import TestExtent.ExtentReport;

public class ItestListenerdata implements ITestListener {
	
	ExtentReports extent=Extent.getExtentReports();
	
	ExtentTest Test;
	@Override
	public void onTestStart(ITestResult result)
	{
	  Test=extent.createTest(result.getName());
	}
	@Override
	public void onTestSuccess(ITestResult result)
	{
		Test.log(Status.PASS, "Test case Passed");
	}
	@Override
	public void onTestSkipped(ITestResult result)
	{
		Test.log(Status.SKIP,"Test Case Skipped");
	}
	@Override
	public void onTestFailure(ITestResult result)
	{
		Test.log(Status.FAIL,"Test case Failed");
	}
	@Override
	public void onFinish(org.testng.ITestContext context)
	{
		extent.flush();
	}
}
