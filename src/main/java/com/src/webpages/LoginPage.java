package com.src.webpages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.src.baseclass.BaseClass;

public class LoginPage extends BaseClass{

	// Page Factory Objects
	
	@FindBy(css = "input#userEmail")
	private WebElement username;

	@FindBy(css = "input[id='userPassword']")
	private WebElement password;
	
	@FindBy(css = ".login-btn")
	private WebElement loginbutton;
	
	@FindBy(xpath = "//h1[text()='Log in']")
	private WebElement logo;
	
	@FindBy (xpath = "//a[text()='Forgot password?']")
	private WebElement forgotpassword;
	
	// Initializing Page Factory Objects	
	public LoginPage() {
		
		PageFactory.initElements(driver, this);
	}	
	
	// Actions performs on Objects
	
	public void loginMethod(String email, String pass) {
		
		username.sendKeys(email);
		password.sendKeys(pass);
		loginbutton.click();
	}
	
	public boolean logoVerify() {
		
	boolean flag = logo.isDisplayed();
	return flag;
	}
	
	public String forgotpasswordlink() {
		
		String text = forgotpassword.getText();
		return text;
	}
	
}
