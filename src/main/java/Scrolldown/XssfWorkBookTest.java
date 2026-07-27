package Scrolldown;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class XssfWorkBookTest {
	
	@Test
	public void SheetTest() throws IOException, InterruptedException
	{
		
	FileInputStream FIS=new FileInputStream("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\XSSFWorkbook\\ExcelReport.xlsx");
	XSSFWorkbook wb=new XSSFWorkbook(FIS);
	XSSFSheet sheet=wb.getSheetAt(0);
	

	
	
	for(int i=1; i<=sheet.getLastRowNum(); i++)
	{
		Row row=sheet.getRow(i);
		String UserName=row.getCell(1).getStringCellValue();
		String Password=row.getCell(2).getStringCellValue();
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.navigate().to("https://www.saucedemo.com/");
		driver.findElement(By.xpath("//*[@id='user-name']")).sendKeys(UserName);
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys(Password);
		driver.findElement(By.xpath("//*[@id='login-button']")).click();
		Thread.sleep(2000);
	
		
		Cell cell=row.createCell(3);
		
		String URL="https://www.saucedemo.com/inventory.html";	
		
		if(driver.getCurrentUrl().equals(URL))
		{
			cell.setCellValue("Pass");
		}
		
		else
		{
			cell.setCellValue("Fail");
		}
		
		
		FileOutputStream FOS=new FileOutputStream("C:\\Users\\ajinkya.more\\OneDrive - Havas\\Desktop\\Program\\Selenium\\XSSFWorkbook\\ExcelReport.xlsx");
		wb.write(FOS);
		driver.close();
		
	}
		
		
		
	}

}
