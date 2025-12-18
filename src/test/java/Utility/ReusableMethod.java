package Utility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReusableMethod {

	
	WebDriver driver;
	
	public ReusableMethod(WebDriver driver) {
		// TODO Auto-generated constructor stub
		
		this.driver=driver;
	}

	public void waitForElementToApear(By locatorName)
	{
		
		// Create an instance of WebDriverWait with a timeout of 20 seconds
				WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

				// Wait until the element is visible
				wait.until(ExpectedConditions.visibilityOfElementLocated(locatorName));
	}
	
	
	
}
