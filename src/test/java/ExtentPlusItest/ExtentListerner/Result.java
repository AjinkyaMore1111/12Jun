package ExtentPlusItest.ExtentListerner;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import org.apache.commons.compress.utils.FixedLengthBlockOutputStream;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSourceType;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Result {
	int sum=0;
	WebDriver driver;
	@Test
	public void Resultdata() throws InterruptedException
	{
	
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");	
	
	WebElement data=driver.findElement(By.xpath("//*[@class='tableFixHead']"));	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	
	js.executeScript("arguments[0].scrollIntoView(true);",data);
	
	//js.executeScript("window.scrollBy(0,1500)","");
	Thread.sleep(3000);
	
   System.out.println(String.format("%-15s|%-15s|%-15s|%-15s","Name","Position","City","Amount"));
   
	List<WebElement>row=driver.findElements(By.xpath("//*[@class=\"tableFixHead\"]//tr[td]"));
	
	for(int i=0; i<=row.size()-1; i++)
	{
		List<WebElement>col=row.get(i).findElements(By.tagName("td"));
		
		String Name=col.get(0).getText();
		String Position=col.get(1).getText();
		String City=col.get(2).getText();
		String Amount=col.get(3).getText();
		
		
		System.out.println(String.format("%-15s|%-15s|%-15s|%-15s",Name,Position,City,Amount));
		
		}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		
	}
	
	
	}
		 
	 
	 

	 
	 

	
		

	           
	           
	        
	        
			
	
			
			
		
			
		
			
			
			
		
	
	
	
	
		
			
            
            
        
				
		
		
	   
	    
		
			
			
			
			
		
		
		
	
		
		
		
		
		
		

		

		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
    


		
	
	
	
	
	
		 
		
		
	

