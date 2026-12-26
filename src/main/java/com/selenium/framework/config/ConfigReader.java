package com.selenium.framework.config;

import io.github.cdimascio.dotenv.Dotenv;

/**
 * Centralized configuration loader supporting {@code .env} files and CI overrides.
 *
 * <p>Resolution precedence (highest to lowest):
 * <ol>
 *   <li>JVM system properties (e.g. {@code -Dbrowser=firefox})</li>
 *   <li>OS environment variables (e.g. GitHub Actions secrets/env)</li>
 *   <li>{@code .env} file at the project root</li>
 *   <li>Hardcoded safe default</li>
 * </ol>
 */
public final class ConfigReader {

    private static final Dotenv DOTENV = Dotenv.configure()
            .directory(".")
            .ignoreIfMalformed()
            .ignoreIfMissing()
            .load();

    private ConfigReader() {
        // Utility class
    }

    /**
     * Resolves a configuration key using the documented precedence order.
     */
    public static String get(String key, String defaultValue) {
        String sysProp = System.getProperty(key);
        if (isNonBlank(sysProp)) {
            return sysProp.trim();
        }

        String sysPropLower = System.getProperty(key.toLowerCase());
        if (isNonBlank(sysPropLower)) {
            return sysPropLower.trim();
        }

        String envVar = System.getenv(key);
        if (isNonBlank(envVar)) {
            return envVar.trim();
        }

        String dotenvVal = DOTENV.get(key);
        if (isNonBlank(dotenvVal)) {
            return dotenvVal.trim();
        }

        return defaultValue;
    }

    public static String getBaseUrl() {
        String url = get("BASE_URL", "https://the-internet.herokuapp.com");
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    public static String getBrowser() {
        return get("BROWSER", "chrome").toLowerCase();
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("HEADLESS", "false"));
    }

    public static int getExplicitWaitSeconds() {
        return parseInt("EXPLICIT_WAIT_SECONDS", 15);
    }

    public static int getPageLoadTimeoutSeconds() {
        return parseInt("PAGE_LOAD_TIMEOUT_SECONDS", 30);
    }

    public static String getTestUsername() {
        return get("TEST_USERNAME", "tomsmith");
    }

    public static String getTestPassword() {
        return get("TEST_PASSWORD", "SuperSecretPassword!");
    }

    public static String getScreenshotDir() {
        return get("SCREENSHOT_DIR", "target/screenshots");
    }

    public static String getReportDir() {
        return get("REPORT_DIR", "target/extent-report");
    }

    private static int parseInt(String key, int defaultValue) {
        String raw = get(key, String.valueOf(defaultValue));
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }

    private static boolean isNonBlank(String value) {
        return value != null && !value.isBlank();
    }
}

