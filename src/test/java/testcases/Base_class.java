package testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;

import org.testng.annotations.BeforeClass;

import org.testng.annotations.Parameters;



public class Base_class {
	
	public static WebDriver driver;
	String expected_url="https://www.tripodeal.com/";
	
	

	@BeforeClass
	public void launch_browser()
	{	
			driver = new ChromeDriver();
			driver.get(expected_url);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	}
	
	
	
	@AfterClass
	public void close_browser()
	{
		driver.quit();
	}
	

}
