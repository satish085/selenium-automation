package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginTest extends BaseTest{
    
	@Test
	public void verifyLogin() {
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("Admin","admin123");
		
		
		 DashboardPage dashboardPage = new DashboardPage(driver);
		 
		  Assertions.assertTrue( dashboardPage.isDashBoardDisplayed(),"Dashboard is not displayed!");

		    System.out.println("Login successful!");
		
	}
	
}
