package com.CRMPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.CRMUtility.Utility;

public class LoginPage 
{
	private WebDriver driver;
	
	// initialize driver
	public LoginPage(WebDriver driver) // base class session driver
	{
		this.driver = driver;
		
	}
	
	// locators
	private By email = By.id("email-id");
	private By pwd = By.id("password");
	private By chkBox = By.id("remember");
	private By btn = By.name("submit-name");
	
	// method
	public String doLogin(String em, String ps)
	{
		driver.findElement(email).sendKeys(em);
		driver.findElement(pwd).sendKeys(ps);
		driver.findElement(chkBox).click();
		driver.findElement(btn).click();
		Utility.getScreenshot(driver);
		return driver.getCurrentUrl();
	}

}
