package ExtentList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestListener;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


@Listeners(ItestListenerdata.class)
public class MainCode {
	
	WebDriver driver;
	
	@BeforeTest
	public void Login()
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		
	}
	@Test
	public void URL()
	{
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
	}
	
	@AfterTest
	public void CloseBrowser()
	{
		driver.close();
	}

}
