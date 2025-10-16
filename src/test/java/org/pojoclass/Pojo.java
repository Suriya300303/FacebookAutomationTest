package org.pojoclass;

import org.baceclass.help;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.PageFactory;

public class Pojo extends help {

	public  Pojo() {
		PageFactory.initElements(driver, this);
	}
	
	@FindAll({
		
		@FindBy(xpath = "//input[@name='email']"),
		@FindBy(xpath = "//input[@id='CustomerEmail']")
		
	})
	public WebElement username;

	public WebElement getUsername() {
		return username;
	}

	@FindAll({
		
		@FindBy(xpath = "//input[@name='pass']"),
		@FindBy(xpath = "//input[@id='CustomerPassword']")
		
	})
	public WebElement userpass;

	public WebElement getUserpass() {
		return userpass;
	}
	
	@FindAll({
		@FindBy(xpath ="//button[text()='Log in']"),
		@FindBy(xpath = "//button[text()='Sign In']")
		
	})
	public WebElement click;

	public WebElement getClick() {
		return click;
	}
	
	
	@FindAll({
		@FindBy(xpath = "//a[text()='Sign up for Facebook']")
	})
	
	public WebElement createaccount;
	
	public WebElement getCreateaccount() {
		return createaccount;
	}
	
	
	@FindAll({
		@FindBy(xpath = "//input[@name='firstname']")
	})
	public WebElement firstname;
	public WebElement getFirstname() {
		return firstname;
	}
	
	@FindAll({
		@FindBy(xpath = "//input[@name='lastname']")
		
	})
	public WebElement lastname;
	public WebElement getLastname() {
		return lastname;
	}
	
	@FindAll({
		@FindBy(xpath = "//input[@id='custom_gender']")
	})
	public WebElement genter;

	public WebElement getGenter() {
		return genter;
	}

	
	@FindAll({
		@FindBy(xpath = "//input[@name='reg_email__']")
	})
	public WebElement mobilenumer;

	public WebElement getMobilenumer() {
		return mobilenumer;
	}

	@FindAll({
		@FindBy(xpath = "//input[@id='password_step_input']")
	})
	public WebElement newpassword;

	public WebElement getNewpassword() {
		return newpassword;
	}



	
	
		

	



	
}
