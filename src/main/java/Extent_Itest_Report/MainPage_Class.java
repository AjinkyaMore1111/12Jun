package Extent_Itest_Report;





import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestListener;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


@Listeners(ItestListener_Class.class)
public class MainPage_Class {
	

	

	WebDriver driver;
	
	@BeforeTest
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	
	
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
