package ExtentPlusItest.ExtentListerner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


@Listeners(MyListener.class)
public class MainTestClass {
	   WebDriver driver;
	@Parameters("Browser")  
	@Test(priority=0)
	public void TestData(String Browser)
	{
		if(Browser.equals("chrome"))
		WebDriverManager.chromedriver().setup();
	    driver = new ChromeDriver();
	    driver.get("https://rahulshettyacademy.com/AutomationPractice/"); 
	}
	  
	       
	
	@Test(priority=1)
	public void TestData1()
	{
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.xpath("hhh")).click();
	}
	@Test
	public void closebrowser()
	{
		driver.quit();
	}
}
