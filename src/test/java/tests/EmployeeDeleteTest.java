
package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.EmployeePage;
import pages.LoginPage;

public class EmployeeDeleteTest extends BaseTest {

    @Test
    public void verifyDeleteEmployee() {

        driver.get("https://opensource-demo.orangehrmlive.com/");

      
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickPIM();

        EmployeePage employeePage = new EmployeePage(driver);

        employeePage.createEmployee("Satish", "DeleteTest");

        dashboardPage.clickPIM();

        employeePage.searchEmployee("Satish DeleteTest");

        Assertions.assertTrue(
            employeePage.isEmployeeDisplayed("Satish", "DeleteTest"),
            "Employee not found before deletion!"
        );

        employeePage.clickDelete("Satish", "DeleteTest");

        employeePage.confirmDelete();

        Assertions.assertTrue(employeePage.isEmployeeDeleted("Satish", "DeleteTest"),
            "Employee was not deleted!"
        );

        System.out.println("Employee deleted successfully!");
    }
}
