package com.src.baseclass;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.src.utilities.Utilies;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	
	public static WebDriver driver;
	public static Properties prop;
	
	
	public BaseClass() {
		
		try {
		prop = new Properties();
		FileInputStream ip = new FileInputStream("D:\\Practice\\Framework\\src\\main\\java\\com\\src\\configuration\\config.properties");
		prop.load(ip);
		} catch(FileNotFoundException e) {
			e.printStackTrace();
		} catch(IOException e) {
			e.printStackTrace();
		}		
	}
	
	public static void initialzation() {
		
		String browserName=System.getProperty("browser")!=null ? System.getProperty("browser"):prop.getProperty("browser");
		
	//String browserName = prop.getProperty("browser");
	
	if(browserName.equals("chrome")) {
		System.setProperty("webdriver.chrome.driver", ".//drivers//chromedriver.exe");
		 driver = new ChromeDriver();
		
	}
	else if(browserName.equals("firefox")) {
		
		 WebDriverManager.firefoxdriver().setup();
		//System.setProperty("webdriver.gecko.driver", ".//drivers//geckodriver.exe");
		 driver = new FirefoxDriver();
	}
	   
	   driver.manage().window().maximize();
	   driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Utilies.implcitlywait));
	   driver.get(prop.getProperty("url"));
	}

}
