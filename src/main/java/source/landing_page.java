package source;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class landing_page {
	
	WebDriver driver;
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(60));
	
	
	@FindBy(xpath="//span[@class='material-symbols-outlined text-white icon-2x']")
	WebElement click_on_sign_image;
	public void click_on_image_landing_page()
	{
		wait.until(ExpectedConditions.visibilityOf(click_on_sign_image));
		click_on_sign_image.click();
	}
	
	@FindBy(xpath="//div[@aria-labelledby='menuDropdownLinks']/a[1]")
	WebElement click_on_login;
	public void click_on_login_landing_page()
	{
		wait.until(ExpectedConditions.visibilityOf(click_on_login));
		click_on_login.click();
	}
	
	public landing_page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	

}
