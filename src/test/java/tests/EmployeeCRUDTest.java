package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.EmployeePage;
import pages.LoginPage;

public class EmployeeCRUDTest extends BaseTest {
  
	@Test
	public void verifyCreateEmployee() {
		
        driver.get("https://opensource-demo.orangehrmlive.com/");
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickPIM();
        
        EmployeePage employeePage = new EmployeePage(driver);
        employeePage.createEmployee("Satish", "CreateTest");
        
        
        Assertions.assertTrue( employeePage.isEmployeeDetailsPageDisplayed(), "Employee creation failed!");
        
        System.out.println("Employee created successfully!");
          
	}
}
