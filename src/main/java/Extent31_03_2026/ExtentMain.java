package Extent31_03_2026;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners(ExtentTest.class)
public class ExtentMain {
	
	
	
WebDriver driver;
	
	@BeforeTest
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
	
	
	}
	@Test
	public void URL()
	{
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
	}
	
	@AfterTest
	public void closeURL()
	{
		driver.close();
	}

	
	






}
