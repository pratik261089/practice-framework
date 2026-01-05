package com.src.listners;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.src.baseclass.BaseClass;
import com.src.reports.ExtentReporter;





public class ListnersClass extends BaseClass implements ITestListener {

	ExtentReports extentReport;
	ExtentTest test;
	private long startTime;
    private long totalExecutionTime;
	
	@Override
	public void onStart(ITestContext context) {
	 extentReport =	ExtentReporter.generateExtentReport();
		
	}

	@Override
	public void onTestStart(ITestResult result) {
		
		String testName=result.getName();

		
		
		
		 
		
		test =extentReport.createTest(testName).assignCategory("Automation Scenarios");
		
		test.log(Status.INFO,testName+ ": Test Case started executing");
		
		startTime = System.currentTimeMillis();
		
	}
	

	@Override
	public void onTestSuccess(ITestResult result) {
		String testName=result.getName();
		long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
		
		
		  
		  
		 
		
		test.pass(testName+ ": Test Case passed" + duration + "milliseconds");
		totalExecutionTime += duration;
		
	
	}

	@Override
	public void onTestFailure(ITestResult result){
		long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        
		 if(result.getStatus()==ITestResult.FAILURE) {
			 
			    String testName=result.getName();
				test.info(result.getThrowable());
				test.fail(testName+ ": Test Case failed"+ duration + "milliseconds");
				
								
				String path = null;
			
	
				
		}
		
		
		 
		  }
		 
		


	@Override
	public void onTestSkipped(ITestResult result) {
		String testName=result.getName();
		test.skip(result.getThrowable());
		test.skip(testName+ ": Test Case skipped");
		
		
		 
		 
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		String testName=result.getName();
		test.skip(result.getThrowable());
		test.fail(testName+ ": Failed due to Timeout");
		
		
		 
		 
	}

	@Override
	public void onFinish(ITestContext context) {
		//ExtentTest totalExecutionTest = extentReport.createTest("Total Execution test");
		//totalExecutionTest.log(Status.INFO, "Total execution time for all test cases: " + totalExecutionTime + " milliseconds");
		extentReport.flush();
			
	
	}
	

}
