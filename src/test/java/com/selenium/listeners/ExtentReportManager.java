package com.selenium.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.selenium.framework.config.ConfigReader;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Thread-safe singleton factory for ExtentReports Spark HTML output.
 */
public final class ExtentReportManager {

    private static ExtentReports extentReports;

    private ExtentReportManager() {
        // Singleton factory
    }

    public static synchronized ExtentReports getReporter() {
        if (extentReports == null) {
            Path reportDir = Path.of(ConfigReader.getReportDir());
            try {
                Files.createDirectories(reportDir);
            } catch (IOException ex) {
                throw new UncheckedIOException("Failed to create report directory: " + reportDir, ex);
            }

            Path reportPath = reportDir.resolve("extent-report.html");
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath.toString());
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("Selenium Java Test Report");
            spark.config().setReportName("The Internet - Automated Test Execution");
            spark.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");

            extentReports = new ExtentReports();
            extentReports.attachReporter(spark);
            extentReports.setSystemInfo("Application", ConfigReader.getBaseUrl());
            extentReports.setSystemInfo("Browser", ConfigReader.getBrowser());
            extentReports.setSystemInfo("Headless", String.valueOf(ConfigReader.isHeadless()));
            extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
            extentReports.setSystemInfo("OS", System.getProperty("os.name"));
        }
        return extentReports;
    }

    public static synchronized void flushReport() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }
}

