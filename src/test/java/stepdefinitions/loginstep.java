package stepdefinitions;

import org.testng.Assert;

import basetest.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class loginstep extends BaseTest{

	LoginPage loginPage;

@Given("user should be on login page")
public void user_should_be_on_login_page() {
   
   
 loginPage=new LoginPage(driver);
 
}

@When("user enter valid usernaem and password")
public void user_enter_valid_usernaem_and_password() {
  loginPage.enterUserName("Admin");
  loginPage.enterPassword("admin123");
}

@When("user click on login button successfully")
public void user_click_on_login_button_successfully() {
	
	loginPage.clickLoginButton();
    
}

@Then("Verif user shoyld navigate to home page")
public void verif_user_shoyld_navigate_to_home_page() throws InterruptedException {
	
	Assert.assertEquals(loginPage.getPageTitle(), "OrangeHRM");
	System.out.println("User is on home page");
	Thread.sleep(5000);
		
    
}



}
