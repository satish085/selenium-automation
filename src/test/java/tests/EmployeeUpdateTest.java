
package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.EmployeePage;
import pages.LoginPage;

public class EmployeeUpdateTest extends BaseTest {

    @Test
    public void verifyUpdateEmployee() {

        driver.get("https://opensource-demo.orangehrmlive.com/");

        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickPIM();

        EmployeePage employeePage = new EmployeePage(driver);
        employeePage.createEmployee("Satish", "UpdateTest");

        dashboardPage.clickPIM();

        employeePage.searchEmployee("Satish UpdateTest");

        Assertions.assertTrue(
            employeePage.isEmployeeDisplayed("Satish", "UpdateTest"),
            "Employee not found!"
        );

        employeePage.clickEdit("Satish", "UpdateTest");
       
        employeePage.updateMiddleName("QA");

        employeePage.saveUpdatedEmployee();

        System.out.println("Employee updated successfully!");
    }
}
