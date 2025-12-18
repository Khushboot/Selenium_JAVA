package com.e2e.HelloWorld;


import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Utility.BaseClass;
import pageObject.LoginObject;
import pageObject.ProductPage;

public class LoginPAge {

	
	
	WebDriver driver;
	
	@BeforeTest
	public void driverSetup() throws IOException
	{
		
		System.out.println("Hello");
		BaseClass bc=new BaseClass();
		driver=bc.initialiseDriver();
		
		
	}
	
	@Test
	public void ValidUserID() throws InterruptedException		
	{
		
		
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		
		LoginObject lob=new LoginObject(driver);
	
		lob.EmailId().sendKeys("khushboo.pandey23@gmail.com");
		lob.password().sendKeys("Test@4321");
		lob.loginBtn().click();
	
		
		// Wait until the element is visible
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("fa-home")));
		
		 ProductPage pp=new  ProductPage(driver);
		 System.out.println("Home button located"+pp.getHomeBtn());
		
		String actual=driver.getCurrentUrl();
		String exp_URl="https://rahulshettyacademy.com/client/#/dashboard/dash";
		Assert.assertEquals(actual, exp_URl);
		
		
		
	
	}
	

	
}
