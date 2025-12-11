package com.base;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.config.ConfigerReader;
import com.utilies.ExtentReport_Test;

import driver.DriverFactory;

public class BaseClass{
	
	public static ExtentReports extentReports;
	
	public static File file;
	
	public static ThreadLocal<ExtentTest> tlTest = new ThreadLocal<>();
	
	public SoftAssert softAssert;
	
	@BeforeMethod(alwaysRun = true)
	public void init() {
		softAssert = new SoftAssert();
	}

	//***********Extent REPORTS**********************
		
	public static void extentReportStart(String location) {
		try {
			extentReports = new ExtentReports();
			file = new File(location);
			ExtentSparkReporter spark = new ExtentSparkReporter(file);
			extentReports.attachReporter(spark);
			extentReports.setSystemInfo("OS",System.getProperty("os.name"));
			extentReports.setSystemInfo("OS Version", System.getProperty("os.version"));
			extentReports.setSystemInfo("User", System.getProperty("user.name"));
			extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
			extentReports.setSystemInfo("Thread",String.valueOf(Thread.currentThread().getId()));
			extentReports.setSystemInfo("Environment",ConfigerReader.get("env"));
			extentReports.setSystemInfo("Application URL",ConfigerReader.get("url"));
			extentReports.setSystemInfo("Browser", System.getProperty("browserName"));
	        extentReports.setSystemInfo("Browser Version", System.getProperty("browserVersion"));
	        extentReports.setSystemInfo("Platform", System.getProperty("os.name"));
	        extentReports.setSystemInfo("Tester", "Dhanush Kumar");
	        extentReports.setSystemInfo("Execution Type", "Local");
		}catch(Exception e) {
			e.printStackTrace();
		}	
	}
	
	public static void extentReportTearDown(String location) {
		try {
			extentReports.flush();
			file = new File(location);
			Desktop.getDesktop().browse((file).toURI());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public String takeScreenshot()  {
		setImplicitWait(10);
		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String folder = System.getProperty("user.dir") + "/screenshots/";
		String filePath = folder + "IMG_" +timeStamp +".png";
		File scrfile = ((TakesScreenshot)DriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);
		File destfile = new File(filePath);
		destfile.getParentFile().mkdirs();  // Create Folder if not Excists
		try {
			FileUtils.copyFile(scrfile, destfile);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return filePath;
	}
	
	
	public void addMetaInfo() {
		ExtentReport_Test.extenttest
			.assignAuthor("Dhanush Kumar K N-SeniorTestAnalystAutomation-SDET :")
			.assignCategory("End to End for Regression Testing")
			.assignDevice("Windows 11 - Chrome");
	}
	
	
	//-------------------Add Detailed Assertion Logs (Expected vs Actual)----------------------------
	public void logAssertion(String expected, String actual, String message) {

	    String html =
	            "<table border='1' style='border-collapse: collapse; width: 50%;'>" +
	            "<tr><th>Assertion Detail</th><th>Value</th></tr>" +
	            "<tr><td>Expected</td><td>" + expected + "</td></tr>" +
	            "<tr><td>Actual</td><td>" + actual + "</td></tr>" +
	            "<tr><td>Status</td><td>" + message + "</td></tr>" +
	            "</table>";

	    ExtentReport_Test.extenttest.info(html);
	}
	
//	String actualText = home.getHeaderText();
//	String expectedText = "Dashboard";
//
//	logAssertion(expectedText, actualText, "Header verification");
//	softAssertEquals(actualText, expectedText, "Header mismatch");
	
	
//--------------Add Test Data Table in Extent Report------------------------------
	
	public void logTestData(Map<String, String> testData) {

	    StringBuilder table = new StringBuilder();

	    table.append("<table border='1' style='border-collapse: collapse; width: 50%;'>");
	    table.append("<tr><th>Key</th><th>Value</th></tr>");

	    for (Map.Entry<String, String> entry : testData.entrySet()) {
	        table.append("<tr><td>").append(entry.getKey())
	                .append("</td><td>")
	                .append(entry.getValue())
	                .append("</td></tr>");
	    }

	    table.append("</table>");

	    ExtentReport_Test.extenttest.info("<b>Test Data:</b><br>" + table);
	}
	
	// Use it :
//	Map<String, String> data = new HashMap<>();
//	data.put("Username", username);
//	data.put("Password", password);
//	data.put("Expected Header", expectedHeader);
//
//	logTestData(data);
	

	
	// Browser helper using DriverFactory
	
	public void launchBrowser(String browser) {
		 DriverFactory.initDriver(browser);
	}
	
	public void launchUrl(String url) {
		DriverFactory.getDriver().get(url);
	}
	
	
	// Basic actions 
	public void type(WebElement element,String text) {
		element.clear();
		element.sendKeys(text);
	}
	
	public void click(WebElement element) {
		element.click();
	}
	
	public void jsClick(WebElement element) {
		((JavascriptExecutor)DriverFactory.getDriver()).executeScript("arguments[0].click();",element);
	}
	
	public void waitForVisible(WebElement element, int seconds) {
		new WebDriverWait(DriverFactory.getDriver(),Duration.ofSeconds(seconds)).until(ExpectedConditions.visibilityOf(element));
	}
	
	//assertion (hard & soft)
	public static void assertEquals(String actual,String expected,String message) {
		System.out.println("Assertion: "+ message);
		System.out.println("Expected: "+ expected);
		System.out.println("Actual: "+ actual);
		Assert.assertEquals(actual, expected,message);
	}
	
	public void softAssertEquals(String actual,String expected,String message) {
		System.out.println("Assertion: "+message);
		System.out.println("Expected: "+expected);
		System.out.println("Actual: "+actual);
		softAssert.assertEquals(actual, expected,message);
	}
	
	public void assertAll() {
		softAssert.assertAll();
	}
	
	// Improved Version of Assertion 
	public void logAssertEquals(String actual, String expected, String message) {
	    if (actual.equals(expected)) {
	        BaseClass.tlTest.get().pass("✔ " + message +
	            " | Expected: " + expected + " | Actual: " + actual);
	    } else {
	        BaseClass.tlTest.get().fail("❌ " + message +
	            " | Expected: " + expected + " | Actual: " + actual);
	    }
	}
	
	public void verifyEquals(String actual, String expected, String message) {
	    try {
	        Assert.assertEquals(actual, expected, message);
	        ExtentReport_Test.extenttest.pass(
	                message + " ✔ <br>Expected: " + expected + "<br>Actual: " + actual
	        );
	    } catch (AssertionError e) {
	        ExtentReport_Test.extenttest.fail(
	                message + " ❌ <br>Expected: " + expected + "<br>Actual: " + actual
	        );
	        throw e;
	    }
	}
	
//------------------Best Practice: Create a reusable method----------------------------
	// TestDATA to Show in ExtentReports
	
	public void logTestData(String key, String value) {
	    String html = "<table border='1' style='border-collapse: collapse;'>"
	            + "<tr><th>Field</th><th>Value</th></tr>"
	            + "<tr><td>" + key + "</td><td>" + value + "</td></tr>"
	            + "</table>";

	    ExtentReport_Test.extenttest.info(html);
	}
	
	// Then use inside test:
//	logTestData("Username", username);
//	logTestData("Expected Header", expectedHeader);
	
	
	
	
	
	
	
	
	
	
	
	
	// ------------------------------
	// IMPLICIT WAIT
	// ------------------------------
	public void setImplicitWait(int seconds) {
	    DriverFactory.getDriver()
	            .manage()
	            .timeouts()
	            .implicitlyWait(Duration.ofSeconds(seconds));
	}


	// ------------------------------
	// EXPLICIT WAITS (Reusable)
	// ------------------------------
	public WebElement waitForVisibility(WebElement element, int seconds) {
	    return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(seconds))
	            .until(ExpectedConditions.visibilityOf(element));
	}

	public WebElement waitForClickable(WebElement element, int seconds) {
	    return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(seconds))
	            .until(ExpectedConditions.elementToBeClickable(element));
	}

	public boolean waitForInvisibility(WebElement element, int seconds) {
	    return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(seconds))
	            .until(ExpectedConditions.invisibilityOf(element));
	}

	public void waitForUrlContains(String text, int seconds) {
	    new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(seconds))
	            .until(ExpectedConditions.urlContains(text));
	}

	public void waitForTitle(String title, int seconds) {
	    new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(seconds))
	            .until(ExpectedConditions.titleContains(title));
	}
	
	// setImplicitWait(10);   // global wait
	
	//Explicit Wait - Visiblity
	//waitForVisibility(loginPage.usernameField, 10).sendKeys("Admin");
	
	//Explicit Wait - Clickable
	//waitForClickable(loginPage.loginButton, 10).click();
	
	//Wait until element disappears
	//waitForInvisibility(loaderIcon, 10);
	
	/*
	 * Recommended Usage Rule

         ✔ Implicit Wait = ONLY once, when launching browser
         ✔ Explicit Wait = Prefer for locating elements, clicking, typing

            Best practice:
            
            launchBrowser("chrome");
	         setImplicitWait(10);
	 */
	
	
	
	
	
	
	
}
