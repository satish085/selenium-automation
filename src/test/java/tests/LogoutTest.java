package tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BaseTest;
import pages.LoginPage;
import pages.DashboardPage;

public class LogoutTest extends BaseTest {

    @Test
    public void verifyLogout() {

        driver.get("https://opensource-demo.orangehrmlive.com/");

      
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickUserDropdown();
        dashboardPage.clickLogout();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        boolean loginPageDisplayed = wait.until(
            ExpectedConditions.urlContains("/auth/login")
        );

        Assertions.assertTrue(loginPageDisplayed, "Logout failed!");

        System.out.println("Logout successful!");
    }
}