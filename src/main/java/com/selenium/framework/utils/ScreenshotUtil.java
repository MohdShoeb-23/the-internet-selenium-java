package com.selenium.framework.utils;

import com.selenium.framework.config.ConfigReader;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Screenshot utility supporting full-viewport captures, element-level captures
 * (Selenium 4), Base64 encoding for ExtentReports, and PNG integrity validation.
 */
public final class ScreenshotUtil {

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private static final byte[] PNG_SIGNATURE = new byte[]{
            (byte) 0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A
    };

    private ScreenshotUtil() {
        // Utility class
    }

    /**
     * Captures a full-viewport screenshot and saves it under {@code SCREENSHOT_DIR}.
     */
    public static Path capturePageScreenshot(WebDriver driver, String namePrefix) {
        Path destination = buildScreenshotPath(namePrefix);
        Path tempFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
        return copyScreenshot(tempFile, destination);
    }

    /**
     * Captures a screenshot of a single visible WebElement (Selenium 4 feature).
     */
    public static Path captureElementScreenshot(WebElement element, String namePrefix) {
        Path destination = buildScreenshotPath(namePrefix);
        Path tempFile = element.getScreenshotAs(OutputType.FILE).toPath();
        return copyScreenshot(tempFile, destination);
    }

    /**
     * Captures a Base64-encoded PNG screenshot for inline embedding in HTML reports.
     */
    public static String captureBase64(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
    }

    /**
     * Validates that the captured file exists, is non-empty, and starts with the PNG magic header.
     */
    public static boolean isValidPng(Path filePath) {
        try {
            if (!Files.exists(filePath) || Files.size(filePath) <= PNG_SIGNATURE.length) {
                return false;
            }
            byte[] bytes = Files.readAllBytes(filePath);
            for (int i = 0; i < PNG_SIGNATURE.length; i++) {
                if (bytes[i] != PNG_SIGNATURE[i]) {
                    return false;
                }
            }
            return true;
        } catch (IOException ex) {
            throw new UncheckedIOException("Failed to validate PNG file: " + filePath, ex);
        }
    }

    private static Path buildScreenshotPath(String namePrefix) {
        String safeName = namePrefix.replaceAll("[^a-zA-Z0-9_-]", "_");
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
        Path directory = Path.of(ConfigReader.getScreenshotDir());
        try {
            Files.createDirectories(directory);
        } catch (IOException ex) {
            throw new UncheckedIOException("Failed to create screenshot directory: " + directory, ex);
        }
        return directory.resolve(safeName + "_" + timestamp + ".png");
    }

    private static Path copyScreenshot(Path source, Path destination) {
        try {
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
            return destination;
        } catch (IOException ex) {
            throw new UncheckedIOException("Failed to save screenshot to: " + destination, ex);
        }
    }
}

