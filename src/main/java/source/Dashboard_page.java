package source;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Dashboard_page {
	
	WebDriver driver;
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(60));
	
	
	@FindBy (xpath="//p[text()='My Booking']")
	WebElement my_booking_heading;
	public boolean verfiy_heading()
	{
		wait.until(ExpectedConditions.visibilityOf(my_booking_heading));
		boolean value=my_booking_heading.isDisplayed();
		return value;
	}

	
	
	public Dashboard_page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
}
