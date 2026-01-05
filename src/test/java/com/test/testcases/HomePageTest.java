package com.test.testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.src.baseclass.BaseClass;
import com.src.webpages.HomePage;
import com.src.webpages.LoginPage;

public class HomePageTest extends BaseClass {

	LoginPage login;
	HomePage home;

	public HomePageTest() {

		super();
	}

	@BeforeTest
	public void setUp() {

		initialzation();
		login = new LoginPage();
		login.loginMethod(prop.getProperty("email"), prop.getProperty("password"));
		home = new HomePage();
	}

	@Test
	public void homepageLogoTest() throws InterruptedException {
		
        Thread.sleep(3000);
		boolean logo = home.homelogoVerify();
		Assert.assertTrue(logo);
	}

	@Test
	public void homepageTextVerifyTest() throws InterruptedException {
        
		Thread.sleep(3000);
		boolean logo = home.hometextVerify();
		Assert.assertTrue(logo);
	}

}
