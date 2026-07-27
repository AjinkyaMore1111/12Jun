package ExtentPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners(Extent_Listener.class)
public class MainCode {

	
	WebDriver driver;
	@BeforeTest
	public void openbrowser()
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
	public void quit()
	{
		driver.close();
	}

}
