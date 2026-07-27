package Scrolldown;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.NoSuchElementException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestData {
	WebDriver driver;
	
@Test
	public void WaitCheck() throws IOException
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\XSSFWorkbook\\ExcelReport.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sheet=wb.getSheetAt(0);
		
		for(int i=1; i<=sheet.getLastRowNum(); i++)
		{
			
	
			XSSFRow row=sheet.getRow(i);
			
			String UserName=row.getCell(1).getStringCellValue();
			String Password=row.getCell(2).getStringCellValue();
		  
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
		    driver.manage().window().maximize();
			driver.navigate().to("https://www.saucedemo.com/");
		
			driver.findElement(By.xpath("//*[@id='user-name']")).sendKeys(UserName);
			driver.findElement(By.xpath("//*[@id='password']")).sendKeys(Password);
			driver.findElement(By.xpath("//*[@id='login-button']")).click();
			
			String URL="https://www.saucedemo.com/inventory.html";
			
			XSSFCell col=sheet.getRow(i).createCell(3);
			
			if(driver.getCurrentUrl().equals(URL))
			{
				col.setCellValue("Pass");
				
			}
			else
			{
				col.setCellValue("False");
			}
			
			
			FileOutputStream FOS=new FileOutputStream("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\XSSFWorkbook\\ExcelReport.xlsx");
			wb.write(FOS);
			
			
			
			
			
			
			
			
		}
	    
	    
	    
				
	}

}
