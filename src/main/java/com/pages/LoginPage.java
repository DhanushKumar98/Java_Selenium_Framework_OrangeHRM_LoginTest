package com.pages;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.config.ConfigerReader;

import driver.DriverFactory;

public class LoginPage extends BaseClass{
	
	public LoginPage() {
		PageFactory.initElements(DriverFactory.getDriver(), this);
	}
	
	@FindBy(xpath = "//input[@name='username']")
	private WebElement txtUsername;
	
	@FindBy(xpath = "//input[@name='password']")
	private WebElement txtPassword;
	
	@FindBy(css = "button[type='submit']")
	private WebElement btnLogin;
	
	
	
	public void enterUsername() {
		setImplicitWait(10);
		waitForVisibility(txtUsername, 5);
		type(txtUsername,ConfigerReader.get("username"));
		logTestData("Username", ConfigerReader.get("username"));
	}
	
	public void enterPassword()  {
		setImplicitWait(10);
		waitForVisibility(txtPassword, 5);
		type(txtPassword, ConfigerReader.get("password"));
		logTestData("Password",ConfigerReader.get("password"));
	}
	
	
	public void clickLogin() throws InterruptedException {
		setImplicitWait(10);
		waitForVisibility(btnLogin, 5);
		click(btnLogin);
		Thread.sleep(3000);
	}
	
	
	

}
