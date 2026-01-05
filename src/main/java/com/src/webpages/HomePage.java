package com.src.webpages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.src.baseclass.BaseClass;

public class HomePage extends BaseClass {

	// Initializing Page Factory Objects
	public HomePage() {

		PageFactory.initElements(driver, this);
	}

	// Page Factory Objects

	@FindBy(xpath = "//p[text()='Automation Practice']")
	private WebElement Homepagelogo;

	@FindBy(xpath = "//b[text()='ZARA COAT 3']")
	private WebElement textverify;

	// Actions performs on Objects

	public boolean homelogoVerify() {

		boolean flag = Homepagelogo.isDisplayed();
		return flag;
	}

	public boolean hometextVerify() {

		boolean flag = textverify.isDisplayed();
		return flag;
	}

}
