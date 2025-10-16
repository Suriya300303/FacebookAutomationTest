package org.StepDefinition;

import org.baceclass.help;
import org.openqa.selenium.WebElement;
import org.pojoclass.Pojo;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Facebook extends help{


@Given("To Configure browser")
public void to_configure_browser() {
    
	browserLaunch("chrome");
	maxwindow();
}

@When("To open facebook login page")
public void to_open_facebook_login_page() {
    launchURL("https://www.facebook.com/login/");
}

@When("To pass valid username and valid userpassword")
public void to_pass_valid_username_and_valid_userpassword() {
  
	Pojo p = new Pojo();
   WebElement username = p.username;
   valuePass(username, "suriya5678");
   WebElement userpass = p.userpass;
   valuePass(userpass, "6534478906"); 
  
}

@When("to click login submit button")
public void to_click_login_submit_button() {
    
	Pojo p = new Pojo();
	WebElement click = p.click;
	btnClick(click);
}


@Then("close page")
public void close_page() {
	
    closeBrowser();
}


}
