
package listeners;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.BeforeTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import org.junit.jupiter.api.extension.TestWatcher;

import com.aventstack.extentreports.ExtentTest;

import base.BaseTest;
import utils.ReportManager;
import utils.ScreenshotUtil;

public class TestListener implements
        BeforeTestExecutionCallback,
        TestExecutionExceptionHandler,
        TestWatcher,
        AfterAllCallback {

    private static Map<String, ExtentTest> tests = new ConcurrentHashMap<>();

    @Override
    public void beforeTestExecution(ExtensionContext context) {

        ExtentTest test = ReportManager.getReportInstance().createTest(context.getDisplayName());
        tests.put(context.getUniqueId(), test);
    }

    @Override
    public void handleTestExecutionException(
            ExtensionContext context, Throwable throwable) throws Throwable {

        ExtentTest test = tests.get(context.getUniqueId());
        BaseTest baseTest =(BaseTest) context.getRequiredTestInstance();

        try {
            String path = ScreenshotUtil.captureScreenshot(
                    baseTest.getDriver(),
                    context.getDisplayName()
            );

            test.addScreenCaptureFromPath(path);

        } catch (Exception e) {
            test.warning("Screenshot could not be attached: "
                    + e.getMessage());
        }

        test.fail(throwable);

        throw throwable;
    }

    @Override
    public void testSuccessful(ExtensionContext context) {

        ExtentTest test = tests.get(context.getUniqueId());

        if (test != null) {
            test.pass("Test passed successfully");
        }
    }

    @Override
    public void afterAll(ExtensionContext context) {

        ReportManager.getReportInstance().flush();
    }
}
