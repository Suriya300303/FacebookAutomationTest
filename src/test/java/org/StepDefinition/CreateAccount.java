package org.StepDefinition;

import java.util.List;
import java.util.Map;

import org.baceclass.help;
import org.openqa.selenium.WebElement;
import org.pojoclass.Pojo;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class CreateAccount extends help{
	
	@Given("To launch the chrome application")
	public void to_launch_the_chrome_application() {
	    
		browserLaunch("chrome");
		maxwindow();
	}

	@When("To give facebook site application")
	public void to_give_facebook_site_application() {
	    
		launchURL("https://www.facebook.com/login/");
	}

	@When("To click the create account button")
	public void to_click_the_create_account_button() {
		Pojo p = new Pojo();
		WebElement createaccount = p.getCreateaccount();
		btnClick(createaccount);
	    
	}

	@When("To enter the firstname")
	public void to_enter_the_firstname(io.cucumber.datatable.DataTable dataTable) {
	    Pojo p = new Pojo();
	    WebElement firstname = p.getFirstname();
	    
	    List<String> asList = dataTable.asList();
	    valuePass(firstname, asList.get(0));
	}

	@When("To enter the lastname")
	public void to_enter_the_lastname(io.cucumber.datatable.DataTable dataTable) {
	    Pojo p = new Pojo();
	    WebElement lastname = p.getLastname();
	    
	    List<String> asList = dataTable.asList();
	    valuePass(lastname, asList.get(3));
	}
	
	

@When("To fill the phone number")
public void to_fill_the_phone_number(io.cucumber.datatable.DataTable dataTable) {
    Pojo p = new Pojo();
    WebElement mobilenumer = p.getMobilenumer();
    Map<String, String> asMap = dataTable.asMap(String.class, String.class);
    valuePass(mobilenumer,asMap.get("facebook"));
}

@When("To fill the new password")
public void to_fill_the_new_password(io.cucumber.datatable.DataTable dataTable) {
    Pojo p = new Pojo();
    WebElement newpassword = p.getNewpassword();
    List<Map<String,String>> asMaps = dataTable.asMaps();
    valuePass(newpassword, asMaps.get(0).get("data3766"));
}

	
	@Then("Close all tabs")
	public void close_all_tabs() {
	    closeBrowser();
	}


}
