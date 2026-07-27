package Scrolldown;

import static org.testng.Assert.assertEquals;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Practice {
	
	WebDriver driver;
	//@Test
	
	//@Test(priority=0)
	//@Test(dependsOnMethods="login")
	@Test(groups= {"smoke"})
	public void PracticeTest() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");

		
		WebElement image=driver.findElement(By.xpath("//*[@id='product']"));
		File SourceFile=image.getScreenshotAs(OutputType.FILE);
		File TargetFile=new File("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\ImageOutput\\18-3-2025-1.png");
		SourceFile.renameTo(TargetFile);
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		
		
		WebElement imagedata=driver.findElement(By.xpath("Test"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(1000));
		wait.until(ExpectedConditions.visibilityOf(imagedata));
		
		
	Wait<WebDriver>Wait=new FluentWait<WebDriver>(driver)
	.withTimeout(Duration.ofSeconds(1000))
	.pollingEvery(Duration.ofSeconds(1000))
	.ignoring(NoSuchElementException.class);
	
	wait.until(ExpectedConditions.visibilityOf(imagedata)).click();
		
  
      
      

		


		
		

		

		
		
	}
	
	
	


}
