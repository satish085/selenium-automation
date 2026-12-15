
package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.EmployeePage;
import pages.LoginPage;

public class EmployeeReadTest extends BaseTest {

    @Test
    public void verifyReadEmployee() {

        driver.get("https://opensource-demo.orangehrmlive.com/");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickPIM();

        EmployeePage employeePage = new EmployeePage(driver);

        employeePage.createEmployee("Satish", "ReadTest");

        dashboardPage.clickPIM();

        employeePage.searchEmployee("Satish ReadTest");

        Assertions.assertTrue(
            employeePage.isEmployeeDisplayed("Satish", "ReadTest"),
            "Employee not found!"
        );

        System.out.println("Employee read successfully!");
    }
}
