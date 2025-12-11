package com.listeners;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.base.BaseClass;
import com.utilies.ExtentReport_Test;


public class TestListener extends BaseClass implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
//		ExtentReport_Test.extenttest = extentReports
//			.createTest(result.getMethod().getMethodName())
//			.assignAuthor("K N DHANUSH KUMAR")
//			.assignCategory("Regression Testing")
//			.assignDevice("Test Started : "+ result.getMethod().getMethodName());
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		try {
			
			String path = new BaseClass().takeScreenshot();

		ExtentReport_Test.extenttest.pass(result.getMethod() + " : Test Passed ",
		MediaEntityBuilder.createScreenCaptureFromPath(path).build());       
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			
			String path = new BaseClass().takeScreenshot();
			
			ExtentReport_Test.extenttest.fail(result.getMethod() + " : Test Failed ",
					MediaEntityBuilder.createScreenCaptureFromPath(path).build());
			
			//Add Exception also
			ExtentReport_Test.extenttest.fail(result.getThrowable());
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
	}

	@Override
	public void onStart(ITestContext context) {
	}

	@Override
	public void onFinish(ITestContext context) {
	
	}
	
	

}
