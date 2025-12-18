package Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import java.nio.file.Path;
import java.nio.file.Paths;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.google.common.io.Files;


public class BaseClass {
	WebDriver driver;
	
	
	
	
	public WebDriver initialiseDriver() throws IOException
	{
		
		Properties prop=new Properties();
		//prop.load needs fis as input
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\java\\resources\\GlobalData.properties");
		prop.load(fis);
		String browserName=prop.getProperty("Browser");
		
		if(browserName.equalsIgnoreCase("chrome"))
		{
		driver=new ChromeDriver();
		
	    }
		else if(browserName.equalsIgnoreCase("Edge"))
		{
			driver=new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		return driver;
      
    }
	
	
	public void getScreenShot()
	{
		
	
		// Capture screenshot using WebDriver's TakesScreenshot interface
        TakesScreenshot ts = (TakesScreenshot) driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		
		//saving screenshot in folder file
		
		File destDir = new File("C:\\khushboo\\Selenium\\HelloWorld\\src\\test\\java\\ScreenShot");
		
		
        File screenshot = ts.getScreenshotAs(OutputType.FILE);  // Capture the screenshot as a file
    

     
       
	}
	
	
	
	
}
