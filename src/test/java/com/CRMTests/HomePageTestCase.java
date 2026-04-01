package com.CRMTests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.CRMPages.HomePage;

public class HomePageTestCase extends BaseClass
{
  @Test(priority=1)
  public void verifyUrl() 
  {
	 String actUrl =  hp.getAppUrl();
	 Assert.assertTrue(actUrl.contains("crm"), "Test Fail : Url not matched!!");
	 System.out.println("Test pass: Url matched!");
  }
  
  
  @Test(priority=2)
  public void verifyTitle()  
  {
	 String actTitle = hp.getAppTitle();
	 Assert.assertTrue(actTitle.contains("Customer"),"Test fail: Title is not matched!");
	 System.out.println("Test Pass : Title matched!");
	 
  }
    
  @Test(priority=3)
  public void verifySignInLink() 
  {
	 String nextPageUrl =  hp.getStatusofLink();
	 Assert.assertTrue(nextPageUrl.contains("login"), "Test Fail : Login Page not open");
	 System.out.println("Test pass : Login page open!!");
	   
  }
}
