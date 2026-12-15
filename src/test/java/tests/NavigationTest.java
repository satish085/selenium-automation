package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;

public class NavigationTest extends BaseTest {
	
	
	@Test
	public void verifyPIMNavigation() {

    driver.get("https://opensource-demo.orangehrmlive.com/");

	LoginPage loginPage= new LoginPage(driver);
	loginPage.login("Admin","admin123");
	
	DashboardPage dashboardPage = new DashboardPage(driver);
	dashboardPage.clickPIM();
	
	Assertions.assertTrue(driver.getCurrentUrl().contains("pim"), "PIM navigation failed");
	
	System.out.println("PIM navigation successful");
	
	}
}
