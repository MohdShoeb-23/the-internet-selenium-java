package com.selenium.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.selenium.framework.driver.DriverFactory;
import com.selenium.framework.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Path;

/**
 * TestNG listener providing structured logging, ExtentReports tracking,
 * and automatic screenshot capture on test failures.
 */
public class TestListener implements ITestListener {

    private static final Logger LOG = LoggerFactory.getLogger(TestListener.class);
    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();

    private ExtentReports extent;

    @Override
    public void onStart(ITestContext context) {
        extent = ExtentReportManager.getReporter();
        LOG.info("Starting TestNG context: {}", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        ExtentTest test = extent.createTest(testName, description == null ? "" : description);
        test.assignCategory(result.getMethod().getGroups());
        CURRENT_TEST.set(test);
        LOG.info("TEST START: {}", testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = CURRENT_TEST.get();
        if (test != null) {
            test.log(Status.PASS, "Test passed successfully.");
        }
        CURRENT_TEST.remove();
        LOG.info("TEST PASS: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Throwable error = result.getThrowable();
        ExtentTest test = CURRENT_TEST.get();

        if (test != null) {
            test.log(Status.FAIL, error);
        }

        WebDriver driver = DriverFactory.getDriver();
        if (driver != null) {
            try {
                Path screenshotFile = ScreenshotUtil.capturePageScreenshot(driver, "FAIL_" + testName);
                String base64 = ScreenshotUtil.captureBase64(driver);
                LOG.error("TEST FAIL: {} | Screenshot saved: {}", testName, screenshotFile);
                if (test != null) {
                    test.fail("Failure screenshot",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
                }
            } catch (Exception ex) {
                LOG.warn("Could not capture failure screenshot for {}: {}", testName, ex.getMessage());
            }
        } else {
            LOG.error("TEST FAIL: {}", testName, error);
        }

        CURRENT_TEST.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = CURRENT_TEST.get();
        if (test != null) {
            test.log(Status.SKIP, result.getThrowable());
        }
        CURRENT_TEST.remove();
        LOG.warn("TEST SKIP: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.flushReport();
        LOG.info("Finished TestNG context: {}", context.getName());
    }
}

