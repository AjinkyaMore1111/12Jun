package ExtentPlusItest.ExtentListerner;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ResultData {
	
	int sum=0;
	WebDriver driver;
	@Test
	public void Login()
	{
	
	driver=new ChromeDriver();
	driver.manage().window().maximize();
driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");	

WebElement data=driver.findElement(By.xpath("//*[@class='tableFixHead']"));	
JavascriptExecutor js=(JavascriptExecutor)driver;

js.executeScript("arguments[0].scrollIntoView(true);",data);
	
	System.out.println(String.format("%-5s|","Price"));
	List<WebElement>PriceRow=driver.findElements(By.xpath("//*[@class='tableFixHead']//tr//td[4]"));
	
	for(int j=0; j<=PriceRow.size()-1; j++)
	{
	    String Price=PriceRow.get(j).getText();
        System.out.println(String.format("%-15s|",Price));
        
        
        int total=Integer.parseInt(Price);
        sum=sum+total;
   
	}
	
    System.out.println("Total" +sum);
	}}
