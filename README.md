# Selenium OrangeHRM Automation

A Maven-based Selenium WebDriver test suite for validating login, navigation,
logout, and employee CRUD workflows in the public OrangeHRM demo application.
The project uses Java 17, Selenium 4, JUnit 5, and ExtentReports.

## Prerequisites

- Java 17 or newer
- Maven 3.8 or newer
- Google Chrome
- ChromeDriver available on the system `PATH`

ChromeDriver is automatically discovered by Selenium when its version matches
the installed Chrome browser.

## Project Structure

```text
src/main/java/pages/       Page Object classes
src/main/java/utils/       WebDriver, report, and screenshot utilities
src/test/java/base/        Shared JUnit setup and teardown
src/test/java/listeners/   ExtentReports and screenshot test listener
src/test/java/tests/       Automated test classes
reports/                   Generated Extent HTML report
screenshots/               Failure screenshots
```

## Run the Tests

From the project root:

```bash
mvn test
```

Run one test class:

```bash
mvn -Dtest=LoginTest test
```

Other available test classes include:

- `EmployeeCRUDTest`
- `EmployeeReadTest`
- `EmployeeUpdateTest`
- `EmployeeDeleteTest`
- `NavigationTest`
- `LogoutTest`

Example:

```bash
mvn -Dtest=EmployeeCRUDTest test
```

## Demo Application Credentials

The tests use the OrangeHRM public demo:

- URL: `https://opensource-demo.orangehrmlive.com/`
- Username: `Admin`
- Password: `admin123`

The demo site may reset or become temporarily unavailable. Test data may also
be reset between runs.

## Reports and Screenshots

- Extent report: `reports/ExtentReport.html`
- Failure screenshots: `screenshots/`

Open `reports/ExtentReport.html` in a browser to view test results.