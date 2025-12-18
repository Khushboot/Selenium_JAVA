package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utility.ReusableMethod;

public class ProductPage extends ReusableMethod{

	WebDriver driver;
	
	
	public ProductPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	
	@FindBy(className="fa-home")
	WebElement homeBtn;
	
	//For sending locators to ReusableMethod waitForElementToApear
	By homeBy=By.className("fa-home");
	
	
	public WebElement getHomeBtn()
	{
		
		waitForElementToApear(homeBy);
		return homeBtn;
		
	}
	
	
	
	
	
}
