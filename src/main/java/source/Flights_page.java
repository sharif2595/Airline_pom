package source;

import java.rmi.server.ExportException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Flights_page {
	
	WebDriver driver;
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(60));
	
	@FindBy(xpath="(//input[@name='return_date_new'])[2]")
	WebElement oneway_checkbox;
	public boolean oneway_checkbox_selected()
	{
		wait.until(ExpectedConditions.visibilityOf(oneway_checkbox));
		boolean value=oneway_checkbox.isSelected();
		return value;
	}
	
	@FindBy(xpath="//input[@id='origin']")
	WebElement oneway_input_orgin;
	public String select_Origin(String orgin_value) throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(oneway_input_orgin));
		oneway_input_orgin.click();
		Thread.sleep(1000);
		oneway_input_orgin.sendKeys(orgin_value);
		Thread.sleep(1000);
		oneway_input_orgin.sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		oneway_input_orgin.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		String value=oneway_input_orgin.getAttribute("value");
		Thread.sleep(1000);
		return value;
		
	}

	
	@FindBy(xpath="//input[@id='destination']")
	WebElement oneway_input_To;
	public String  select_depart(String depart_value) throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(oneway_input_To));
		oneway_input_To.click();
		Thread.sleep(2000);
		oneway_input_To.sendKeys(depart_value);
		Thread.sleep(2000);
		oneway_input_To.sendKeys(Keys.DOWN);
		Thread.sleep(2000);
		oneway_input_To.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		String value=oneway_input_To.getAttribute("value");
		Thread.sleep(2000);
		return value;
	}
	
	
	
	
	@FindBy(xpath="//input[@name='trip_start_date']")
	WebElement trip_start_date;
	@FindBy (xpath="(//div[@class='picker__box'])[1]")
	WebElement date_popup;
	@FindBy (xpath="(//div[@class='picker__month'])[1]")
	WebElement month_element;
	@FindBy (xpath="(//div[@class='picker__year'])[1]")
	WebElement year_element;
	@FindBy(xpath="(//div[@title='Next month'])[1]")
	WebElement next_button;
	public void select_start_date(WebDriver driver, String date_month, String date_year,String Day) throws InterruptedException
	{
		
		wait.until(ExpectedConditions.visibilityOf(trip_start_date));
		trip_start_date.click();
		Thread.sleep(5000);
		wait.until(ExpectedConditions.visibilityOf(month_element));
		String month_value=month_element.getText();
		wait.until(ExpectedConditions.visibilityOf(year_element));
		String year_value=year_element.getText();
		while(!(month_value.equals("November") && year_value.equals("2025")))
		{
			wait.until(ExpectedConditions.visibilityOf(next_button));
			next_button.click();
			Thread.sleep(2000);
			month_value=month_element.getText();
			year_value=year_element.getText();	
		}
		
		driver.findElement(By.xpath("//table[@id='dateNew_table']//tr//td//div[text()='"+Day+"']")).click();
		Thread.sleep(2000);
		
		
	}
	
	

	//return to date text
	@FindBy(xpath="//input[@name='trip_start_date']")
	WebElement trip_start_date_element;
	public String get_start_date()
	{
		wait.until(ExpectedConditions.visibilityOf(trip_start_date_element));
		String date_value=trip_start_date_element.getAttribute("value");
		return date_value;
	}
	
	
	
	@FindBy (xpath="//input[@name='traveller']")
	WebElement inputbox;
	@FindBy (xpath="//select[@name='classi']")
	WebElement traveller_cabin;
	@FindBy (id="classi")
	WebElement flig_class;
	
	public void select_cabin(String flight_class) throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(inputbox));
		inputbox.click();
		wait.until(ExpectedConditions.visibilityOf(traveller_cabin));
		traveller_cabin.click();
		wait.until(ExpectedConditions.visibilityOf(flig_class));
		Select sel=new Select(traveller_cabin);
		sel.selectByVisibleText(flight_class);
		Thread.sleep(2000);
	}
	
	
	@FindBy(id="search_btn_home")
	WebElement Searh_home_page;
	public boolean click_on_search_button()
	{
		wait.until(ExpectedConditions.visibilityOf(Searh_home_page));
		boolean value=Searh_home_page.isEnabled();
		Searh_home_page.click();
		return value;
	}
	
	
	
	//round_trip checkbox
	
	@FindBy (id = "returnDateRequiredYes")
	WebElement return_check_box;
	public boolean select_return_checkbox()
	{
		wait.until(ExpectedConditions.visibilityOf(return_check_box));
		boolean check_box_value_before_click=return_check_box.isSelected();
		System.out.println("round trip checkbox  value before clicking --->" + " "+ check_box_value_before_click) ;
		if (check_box_value_before_click==false) 
		{
			return_check_box.click();
		}
		boolean check_box_value_after_click=return_check_box.isSelected();
		System.out.println("round trip checkbox  value after clicking --->" + " "+ check_box_value_after_click) ;
		
		return check_box_value_after_click;
	}
	
	
	
	
	
	
	
	
	//return date element
	@FindBy(xpath="//input[@name='trip_end_date']")
	WebElement trip_return_date;
	@FindBy (xpath="(//div[@class='picker__box'])[2]")
	WebElement date__return_popup;
	@FindBy (xpath="(//div[@class='picker__month'])[2]")
	WebElement month_return_element;
	@FindBy (xpath="(//div[@class='picker__year'])[2]")
	WebElement year_return_element;
	@FindBy(xpath="(//div[@title='Next month'])[2]")
	WebElement next__return_button;
	public void select_return_date(WebDriver driver, String date_month, String date_year,String Day) throws InterruptedException
	{
		
		wait.until(ExpectedConditions.visibilityOf(trip_return_date));
		trip_return_date.click();
		Thread.sleep(5000);
		wait.until(ExpectedConditions.visibilityOf(month_return_element));
		String month_value=month_return_element.getText();
		wait.until(ExpectedConditions.visibilityOf(year_return_element));
		String year_value=year_return_element.getText();
		while(!(month_value.equals("November") && year_value.equals("2025")))
		{
			wait.until(ExpectedConditions.visibilityOf(next__return_button));
			next__return_button.click();
			Thread.sleep(2000);
			month_value=month_return_element.getText();
			year_value=year_return_element.getText();	
		}
		
		driver.findElement(By.xpath("//table[@id='dateNewRet_table']//tr//td/div[@class='picker__day picker__day--infocus' and text()='"+Day+"']")).click();
		Thread.sleep(2000);
		
		
	}
	
	
	//return to date text
	@FindBy(xpath="//input[@name='trip_end_date']")
	WebElement trip_return_text_element;
	public String get_return_date()
	{
		wait.until(ExpectedConditions.visibilityOf(trip_return_text_element));
		String date_value=trip_return_text_element.getAttribute("value");
		return date_value;
	}
	
	
	
	
	
	
	
	
	
	
	
	public Flights_page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
}
