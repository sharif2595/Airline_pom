package testcases;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import source.Dashboard_page;
import source.landing_page;
import source.login_page;

public class TC_003_invaild_cred  extends Base_class 
{
	

	SoftAssert sa= new SoftAssert();
	String expected_url="https://www.tripodeal.com/";
	

	@Test(priority = 1)
	public void verify_url()
	{
	
		String actual_url=driver.getCurrentUrl();
		sa.assertEquals(actual_url, expected_url);
		sa.assertAll();
		
	}
	
	@Test(priority = 2)
	public void navigate_to_signup() throws InterruptedException
	{
		landing_page lp=new landing_page(driver);
		lp.click_on_image_landing_page();
		lp.click_on_login_landing_page();
	
	}
	
	
	@Test(priority = 3,dataProvider = "invaild_cred", dataProviderClass = utils.data_provider.class)
	public void login_vaid_cred(String username, String password) throws InterruptedException
	{
		login_page login_page=new login_page(driver);
		login_page.input_email(username);
		login_page.input_password(password);
		
	
	}
	
	@Test(priority = 4, dataProvider = "invaild_cred", dataProviderClass = utils.data_provider.class)
	public void Check_login_cred(String username, String password) throws InterruptedException
	{
		login_page login_page=new login_page(driver);
		String email_value=login_page.get_email_id();
		sa.assertEquals(email_value, username, "email id is wrong");
		String password_value=login_page.get_passkey();
		sa.assertEquals(password_value,password, "passkey is wrong");
		sa.assertAll();
	}
	
	@Test(priority = 5)
	public void click_login_button() throws InterruptedException
	{
		login_page login_page=new login_page(driver);
		boolean button_enabled=login_page.click_on_submit();
		sa.assertEquals(button_enabled, true);
		sa.assertAll();
	}
	
	@Test(priority = 6)
	public void verfiy_error_container() throws InterruptedException
	{
		login_page login_page=new login_page(driver);
		boolean error_container=login_page.error_conainer_is_displayed();
		sa.assertEquals(error_container, true);
		sa.assertAll();
	}
	
	@Test(priority = 7, dataProvider = "invaild_cred_msg", dataProviderClass = utils.data_provider.class)
	public void verfiy_error_msg(String error_msg) throws InterruptedException
	{
		login_page login_page=new login_page(driver);
		String error_container_msg=login_page.error_msg_is_displayed();
		sa.assertEquals(error_container_msg, error_msg);
		sa.assertAll();
	}

}
