package ExtentPlusItest.ExtentListerner;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import TestExtent.ExtentReport;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Practice {
	


	WebDriver driver;
	@Test
	public void Login(WebDriver driver) throws InterruptedException
	{
    WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");

	}

	
	
	
	

	}


