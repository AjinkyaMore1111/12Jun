package Scrolldown;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollDown_Page {
	WebDriver driver;
	@Test
	public void scroll()
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.navigate().to("https://www.saucedemo.com/");
	    
	    JavascriptExecutor js=(JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,1500)","");
	    
	    
	    WebElement MouseHover=driver.findElement(By.xpath("//*[id='mousehover']"));
	    JavascriptExecutor js1=(JavascriptExecutor)driver;
	    
	    js1.executeScript("arguments[0].scrollIntoView(true);", MouseHover);
	    
		
		
	}

}
