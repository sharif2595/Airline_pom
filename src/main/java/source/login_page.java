package source;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class login_page {
	
	WebDriver driver;
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(60));
	
	
	@FindBy (id="email")
	WebElement email_element;
	public void input_email(String email_id)
	{
		wait.until(ExpectedConditions.visibilityOf(email_element));
		email_element.click();
		email_element.sendKeys(email_id);
	}
	public String get_email_id()
	{
		wait.until(ExpectedConditions.visibilityOf(email_element));
		String value=email_element.getAttribute("value");
		return value;
	}
	
	
	@FindBy (id="password")
	WebElement password_element;
	public void input_password(String passkey)
	{
		wait.until(ExpectedConditions.visibilityOf(password_element));
		password_element.click();
		password_element.sendKeys(passkey);
	}
	public String get_passkey()
	{
		wait.until(ExpectedConditions.visibilityOf(password_element));
		String value=password_element.getAttribute("value");
		return value;
	}
	
	@FindBy(xpath="//button[@name='submit']")
	WebElement submit_button;
	public boolean click_on_submit()
	{
		wait.until(ExpectedConditions.elementToBeClickable(submit_button));
		boolean value=submit_button.isEnabled();
		if (value==true)
		{
			submit_button.click();
		}
		else
		{
			System.out.println("button not enabled");
		}
		
		return value;
	}
	
	
	
	
	@FindBy(xpath="//div[@class='alert alert-dismissible alert-danger']")
	WebElement error_container;
	public boolean error_conainer_is_displayed()
	{
		wait.until(ExpectedConditions.elementToBeClickable(error_container));
		boolean value=error_container.isDisplayed();
		return value; 
	}
	
	@FindBy(xpath="//div[@class='alert alert-dismissible alert-danger']//ul/li")
	WebElement error_msg;
	public String error_msg_is_displayed()
	{
		wait.until(ExpectedConditions.elementToBeClickable(error_msg));
		String value=error_msg.getText();
		return value; 
	}
	
	
	public login_page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
