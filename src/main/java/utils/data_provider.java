package utils;

import org.testng.annotations.DataProvider;

public class data_provider {

	@DataProvider(name = "user_cred")
	public Object[][] cred_data() {
		Object[][] d1 = new Object[1][2];
		d1[0][0] = "zafarsharif824@gmail.com";
		d1[0][1] = "Zafar@123";
		return d1;

	}

	@DataProvider(name = "invaild_cred")
	public Object[][] invaild_cred() {
		Object[][] d1 = new Object[1][2];
		d1[0][0] = "zafarsharif824@gmail.com";
		d1[0][1] = "12345";
		return d1;
	}

	@DataProvider(name = "invaild_cred_msg")
	public Object[][] invaild_cred_msg() {
		Object[][] d1 = new Object[1][1];
		d1[0][0] = "Invalid credentials.";
		return d1;
	}
	
	// data for one way search flight
	@DataProvider(name="data_source_flight")
	public Object[][] oneway_source_Data() {
		Object[][] d1 = new Object[1][2];
		d1[0][0] = "New Delhi";
		d1[0][1] = "New Delhi (DEL)";
		return d1;
	}

	// data for one way search flight
	@DataProvider(name="data_destination_flight")
	public Object[][] oneway_destination_Data() {
		Object[][] d1 = new Object[1][2];
		d1[0][0] = "Paris";
		d1[0][1] = "Paris (CDG)";
		return d1;
	}

	// data for one way search flight
	@DataProvider(name="data_travel_date")
	public Object[][] select_travel_Date() {
		Object[][] d1 = new Object[1][3];
		d1[0][0] = "November";
		d1[0][1] = "2025";
		d1[0][2] = "26";
		return d1;
	}
	
	// data for two way return search flight
		@DataProvider(name="data_return_date")
		public Object[][] select_return_Date() {
			Object[][] d1 = new Object[1][3];
			d1[0][0] = "November";
			d1[0][1] = "2025";
			d1[0][2] = "30";
			return d1;
		}

	

	// data for one way search flight
	@DataProvider(name="data_flight_class")
	public Object[][] select_flight_class_data() 
	{
		return new Object[][]
		{
            {"Business"}
        };
	}
}
