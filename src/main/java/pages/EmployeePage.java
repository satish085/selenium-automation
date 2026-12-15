
package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EmployeePage {

    WebDriver driver;

    // create
    By addButton = By.xpath("//button[normalize-space()='Add']");
    By firstName = By.name("firstName");
    By lastName = By.name("lastName");
    By saveButton = By.cssSelector("button[type='submit']");

    //search
    By employeeNameSearch = By.xpath(
        "//label[text()='Employee Name']/following::input[1]"
    );
    By searchButton = By.xpath("//button[normalize-space()='Search']");

    //update
    By middleName = By.name("middleName");

    // delete
    By confirmDeleteButton = By.xpath(
        "//button[normalize-space()='Yes, Delete']"
    );

    public EmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    // create

    public void clickAdd() {
        driver.findElement(addButton).click();
    }

    public void enterEmployeeDetails(String first, String last) {
        driver.findElement(firstName).sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }

    public boolean isEmployeeDetailsPageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(
            ExpectedConditions.urlContains("viewPersonalDetails")
        );
    }

    public void createEmployee(String first, String last) {
        clickAdd();
        enterEmployeeDetails(first, last);
        clickSave();
        isEmployeeDetailsPageDisplayed();
    }


    private By getEmployeeResult(String first, String last) {
        return By.xpath(
            "//div[contains(@class,'oxd-table-card') and contains(.,'"
            + first + "') and contains(.,'" + last + "')]"
        );
    }

    //search

    public void searchEmployee(String name) {

        driver.findElement(employeeNameSearch).clear();
        driver.findElement(employeeNameSearch).sendKeys(name);

        By employeeSuggestion = By.xpath(
            "//div[@role='option']//span[normalize-space()='"
            + name + "']"
        );

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(
            ExpectedConditions.elementToBeClickable(employeeSuggestion)
        ).click();

        driver.findElement(searchButton).click();
    }

    public boolean isEmployeeDisplayed(String first, String last) {
        return driver.findElement(
            getEmployeeResult(first, last)
        ).isDisplayed();
    }

    //update

    public void clickEdit(String first, String last) {

        By editButton = By.xpath(
            "//div[contains(@class,'oxd-table-card') and contains(.,'"
            + first + "') and contains(.,'" + last
            + "')]//button[.//i[contains(@class,'bi-pencil-fill')]]"
        );

        driver.findElement(editButton).click();
    }

    public void updateMiddleName(String name) {
        driver.findElement(middleName).clear();
        driver.findElement(middleName).sendKeys(name);
    }

    public void saveUpdatedEmployee() {
        driver.findElement(saveButton).click();
    }

    //delete

    public void clickDelete(String first, String last) {

        By deleteButton = By.xpath(
            "//div[contains(@class,'oxd-table-card') and contains(.,'"
            + first + "') and contains(.,'" + last
            + "')]//button[.//i[contains(@class,'bi-trash')]]"
        );

        driver.findElement(deleteButton).click();
    }

    public void confirmDelete() {
        driver.findElement(confirmDeleteButton).click();
    }

    public boolean isEmployeeDeleted(String first, String last) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(
            ExpectedConditions.invisibilityOfElementLocated(
                getEmployeeResult(first, last)
            )
        );
    }
}
