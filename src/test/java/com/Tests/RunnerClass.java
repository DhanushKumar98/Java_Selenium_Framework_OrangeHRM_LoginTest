package com.Tests;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.base.BaseClass;
import com.pageObjectManager.PageObjectManager;
import com.utilies.ExtentReport_Test;

public class RunnerClass extends BaseClass {

	PageObjectManager pageobjectmanager = new PageObjectManager();

	@BeforeSuite
	private void extentReportStart() {
		extentReportStart("B:\\WorkSpace For Eclipse\\SeleniumJavaFramework\\reports");
	}

	@Parameters({ "browser" })
	@BeforeTest
	private void setUp(String browser) {
		launchBrowser(browser);
		// launchBrowser(pageobjectmanager.getConfigerReader().get("browser"));
		launchUrl(pageobjectmanager.getConfigerReader().get("url"));
	}

	@Test(priority = 1)
	private void loginPage() throws InterruptedException {
		ExtentReport_Test.extenttest = extentReports
				.createTest(
						"OrangeHRM Test" + " : " + Thread.currentThread().getStackTrace()[1].getMethodName().toString())
				.info("OrangeHRM Login Functionality Test Results : ");
		// addMetaInfo();

		pageobjectmanager.getLoginPage().enterUsername();
		pageobjectmanager.getLoginPage().enterPassword();
		pageobjectmanager.getLoginPage().clickLogin();

	}

	@Test(priority = 2)
	private void homePage() {
		ExtentReport_Test.extenttest = extentReports
				.createTest(
						"OrangeHRM Test" + " : " + Thread.currentThread().getStackTrace()[1].getMethodName().toString())
				.info("OrangeHRM Home Page Functionality Test Result : ");
		// addMetaInfo();
		pageobjectmanager.getHomePage().getHeaderText();
		pageobjectmanager.getHomePage().validation();
	}

	@AfterTest
	private void termination() {
		pageobjectmanager.getDriverFactory().quitDriver();
	}

	@AfterSuite
	private void extentReportTearDown() {
		extentReportTearDown("B:\\WorkSpace For Eclipse\\SeleniumJavaFramework\\reports\\index.html");
	}

}