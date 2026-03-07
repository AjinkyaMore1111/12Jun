package SeleniumTest;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumPractice {
	WebDriver driver;
	
	@Test
	public void TestData() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		 driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		 
List<WebElement>list=driver.findElements(By.xpath("//*[@id=\"radio-btn-example\"]/fieldset//input[@type='radio']"));

for(int i=0; i<=list.size()-1; i++)
{
list.get(i).click();
Thread.sleep(2000);
}


driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));


WebElement text=driver.findElement(By.xpath("//*[@type='text']"));


//WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(100));
//wait.until(ExpectedConditions.visibilityOf(text)).click();*/



Wait<WebDriver>wait2=new FluentWait<WebDriver>(driver)
.withTimeout(Duration.ofSeconds(1000))
.pollingEvery(Duration.ofSeconds(1000))
.ignoring(NoSuchElementException.class);


WebElement dropdown=driver.findElement(By.xpath("//*[@id='dropdown-class-example']"));
Select drop=new Select(dropdown);
drop.selectByValue("Test");
drop.selectByIndex(0);
drop.selectByVisibleText("test");








		
		 	
		 
		
	}

}
