package ExtentPlusItest.ExtentListerner;



import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class MyListener implements ITestListener {
	
	
	
	 ExtentReports extent = ExtentManager.getextentReports();
	    ExtentTest test;

	   @Override
	    public void onTestStart(ITestResult result) {
	        test = extent.createTest(result.getName());
	        test=extent.createTest(result.getName());
	     
	        
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	    	
	        test.log(Status.PASS,"Test Case Passed");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        test.fail(result.getThrowable());
	        test.log(Status.FAIL,"Test case Failed");
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	     
	        test.log(Status.SKIP,"Test case Skipped");
	    }

	    @Override
	    public void onFinish(org.testng.ITestContext context) {
	        extent.flush();
	        
	    }
	
	
	
	

}
