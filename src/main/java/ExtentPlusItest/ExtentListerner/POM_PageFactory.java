package ExtentPlusItest.ExtentListerner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_PageFactory {
	
	
	WebDriver driver;
	
	public POM_PageFactory(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath="//*[@id='user-name']")
	WebElement txt_UserName;
	
	@FindBy(xpath ="//*[@id='password']")
	WebElement txt_password;

	@FindBy(xpath="//*[@id='login-button']")
	WebElement Login_btn;
	
	
	public void SetUserName(String User)
	{
		txt_UserName.sendKeys(User);
	}
	
	public void SetPassword(String Password)
	{
	txt_password.sendKeys(Password);	
	}
	
	public void Login() {
		{
			Login_btn.click();
		}
		
	}
	
	
	
	

}
