package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginObject {

	
	WebDriver driver;
	
	public LoginObject(WebDriver driver)
	{
		
		this.driver=driver;
		
		//Intialiting all the webelement 
		PageFactory.initElements(driver, this);
		
	}
	
	
	
	@FindBy(xpath="//input[@id='userEmail']")
     WebElement EmailId;
	
	public  WebElement EmailId()
	{
		return EmailId;
		
	}
     
	@FindBy(id="userPassword")
	WebElement password;
	
	public WebElement password()
	{
			return  password;
	}
	
	
	@FindBy(name="login")
	WebElement loginBtn;
	
	public WebElement loginBtn()
	{
		return loginBtn;
		
	}
	
	
	
}
