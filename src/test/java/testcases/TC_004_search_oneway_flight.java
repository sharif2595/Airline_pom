package testcases;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import source.Flights_page;



public class TC_004_search_oneway_flight extends Base_class
{
	

	SoftAssert sa= new SoftAssert();
	String expected_url="https://www.tripodeal.com/";
	

	@Test(priority = 1)
	public void verify_url()
	{
	
		String actual_url=driver.getCurrentUrl();
		sa.assertEquals(actual_url, expected_url);
		sa.assertAll();
		Reporter.log("verfiy the url");
		
	}
	@Test(priority = 2)
	public void verify_one_way_checkbox_is_selected()
	{
	
		Flights_page Flights_page=new Flights_page(driver);
		boolean oneway_check_box_value=Flights_page.oneway_checkbox_selected();
		sa.assertTrue(oneway_check_box_value);
		sa.assertAll();
		Reporter.log("verify the one way checkbox");
		
		
	}
	
	@Test(priority = 2, dataProviderClass = utils.data_provider.class, dataProvider = "data_source_flight")
	public void input_origin_flight(String source_flight, String source_flight_short_name)throws InterruptedException
	{
	
		Flights_page Flights_page=new Flights_page(driver);
		String from_input_value=Flights_page.select_Origin(source_flight);
		sa.assertEquals(from_input_value, source_flight_short_name);
		sa.assertAll();
		Reporter.log("input the source flight");
		
	}
	
	@Test(priority = 3, dataProviderClass=utils.data_provider.class, dataProvider = "data_destination_flight")
	public void input_depart_flight(String desn_flight, String desn_flight_short_name)throws InterruptedException
	{
	
		Flights_page Flights_page=new Flights_page(driver);
		String depart_value=Flights_page.select_depart(desn_flight);
		sa.assertEquals(depart_value, desn_flight_short_name);
		sa.assertAll();
		Reporter.log("input the destination flight");
		
	}
	

	@Test(priority = 4,dataProviderClass = utils.data_provider.class, dataProvider ="data_travel_date")
	public void select_date(String month,String year,String day)throws InterruptedException
	{
	
		Flights_page Flights_page=new Flights_page(driver);
		Flights_page.select_start_date(driver,month,year,day);
		Reporter.log("select the date of journey");
	}
	
	@Test(priority = 5,dataProviderClass = utils.data_provider.class, dataProvider = "data_flight_class")
	public void select_economy(String flight_class)throws InterruptedException
	{
	
		Flights_page Flights_page=new Flights_page(driver);
		Flights_page.select_cabin(flight_class);
		Reporter.log("select the flight class");
	}
	
	@Test(priority = 6)
	public void click_search_button()throws InterruptedException
	{
		Flights_page Flights_page=new Flights_page(driver);
		boolean search_button_displayed=Flights_page.click_on_search_button();
		sa.assertEquals(search_button_displayed, true);
		Thread.sleep(5000);
		sa.assertAll();
		Reporter.log("Click on search Button");
	}
	
	
	
}
