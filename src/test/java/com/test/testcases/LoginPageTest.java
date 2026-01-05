package com.test.testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.src.baseclass.BaseClass;
import com.src.webpages.LoginPage;

public class LoginPageTest extends BaseClass {
	
	LoginPage login;
	
	public LoginPageTest() {
		
		super();
	}
	
	@BeforeTest
	public void setUp() {
		
		initialzation();
		 login = new LoginPage();
	}
	
	@Test ()
	public void loginTest() {
		
		login.loginMethod(prop.getProperty("email"), prop.getProperty("password"));
	}
	
	@Test
	public void logoverification() {
	
		
	boolean flag =	login.logoVerify();
	Assert.assertTrue(flag);
	}
	
	@Test
	public void forgotPasswordTest() {
		
		String text = login.forgotpasswordlink();
		System.out.println(text);
		Assert.assertEquals(text, "Forgot password?");
	}

}
