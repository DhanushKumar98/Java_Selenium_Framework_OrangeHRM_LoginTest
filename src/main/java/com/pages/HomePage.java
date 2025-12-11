package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

import driver.DriverFactory;

public class HomePage extends BaseClass {

	public HomePage() {
		PageFactory.initElements(DriverFactory.getDriver(), this);
	}

	@FindBy(tagName = "h6")
	private WebElement header;

	public String getHeaderText() {
		setImplicitWait(10);
		return header.getText();
	}

	public void validation() {
		verifyEquals(getHeaderText(), "Dashboard", "Dashboard header Validation");
		logTestData("Expected Header : ", header.getText());
	}
}
