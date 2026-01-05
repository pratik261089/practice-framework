package com.src.reports;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.src.baseclass.BaseClass;

public class ExtentReporter extends BaseClass {
	
	
	public ExtentReporter() {
		super();
	}
	public static ExtentReports generateExtentReport() {
		
		
		
		ExtentReports extent=new ExtentReports();
		File extenReportFile= new File(System.getProperty("user.dir")+"\\test-output\\frameworkreport.html");
		//File extenReportFile= new File("extent-reports/spark-test-report.html");
		ExtentSparkReporter spark = new ExtentSparkReporter(extenReportFile);
		
		spark.config().setTheme(Theme.DARK);
		spark.config().setTimelineEnabled(true);
		//spark.config().isTimelineEnabled();
		
		spark.config().setReportName("Magnifi Test Automation Results Report");
		spark.config().setDocumentTitle("Magnifi Automation Report");
		spark.config().setTimeStampFormat("dd/MM/yyyy hh:mm:ss");
		
	
		extent.attachReporter(spark);
	
		extent.setSystemInfo("Application URL", prop.getProperty("websiteUrl"));
		extent.setSystemInfo("Browser Name", "GoogleChrome");
		extent.setSystemInfo("Email", prop.getProperty("username"));
		
		
		
		return extent; 
		
	}

}
