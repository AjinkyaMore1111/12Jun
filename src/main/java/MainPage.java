import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;



@Listeners(ItestListenerTest.class)

public class MainPage {
	
	
	
	
	
	
	WebDriver driver;
	@BeforeTest
	public void OpenBrowser()
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
	
		
	}
	@Test
	public void Open() throws InterruptedException
	{
		driver.navigate().to("https://uatui.luxepolis.com/");
		Thread.sleep(5000);
		WebElement usericon=driver.findElement(By.xpath("//i[contains(@class,'lp--user')]"));
		Actions action=new Actions(driver);
		action.moveToElement(usericon);
		action.click(usericon).build().perform();
		
	}
	
	//@AfterTest
	public void closeBrowser()
	{
		driver.close();
	}
	
	

}
