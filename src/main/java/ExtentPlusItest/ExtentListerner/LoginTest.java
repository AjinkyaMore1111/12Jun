package ExtentPlusItest.ExtentListerner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest  {
	
	
	

	

	WebDriver driver;
	POM_PageFactory Loginpage;
	
	@BeforeMethod
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.saucedemo.com/");
		Loginpage = new POM_PageFactory(driver);
	}
	
	@Test
	public void VerifyLogin()
	{
		
		Loginpage.txt_UserName.sendKeys("standard_user");
		Loginpage.txt_password.sendKeys("secret_sauce");
		Loginpage.Login_btn.click();
	}
	@AfterMethod
	public void Teardown()
	{
		driver.close();
	}

	

}
