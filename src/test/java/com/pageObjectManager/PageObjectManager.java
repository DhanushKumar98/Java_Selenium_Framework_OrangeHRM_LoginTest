package com.pageObjectManager;

import com.config.ConfigerReader;
import com.pages.HomePage;
import com.pages.LoginPage;

import driver.DriverFactory;

public class PageObjectManager {
	
	private LoginPage loginPage;
	private HomePage homePage;
	private ConfigerReader configerReader;
	private DriverFactory driverFactory;
	
	
	
	
	public LoginPage getLoginPage() {
		if(loginPage == null) {
			loginPage = new LoginPage();
		}
		return loginPage;
	}
	
	public HomePage getHomePage() {
		if(homePage == null) {
			homePage = new HomePage();
		}
		return homePage;
	}
	
	public ConfigerReader getConfigerReader() {
		if(configerReader == null) {
			configerReader = new ConfigerReader();
		}
		return configerReader;
	}
	
	public DriverFactory getDriverFactory() {
		if(driverFactory == null) {
			driverFactory = new DriverFactory();
		}
		return driverFactory;
	}
	
	
	
	
	
	
	
	
	
	

}
