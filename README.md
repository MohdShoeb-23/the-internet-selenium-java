# The Internet — Selenium Java Automation Framework

A clean, portfolio-ready **Selenium 4 + Java + TestNG + Maven** UI automation framework built against [the-internet.herokuapp.com](https://the-internet.herokuapp.com), designed to demonstrate maintainable test architecture and real-world CI/CD practices.

## Key Highlights

- **Strict Separated Page Object Model (POM)**: Page Objects (locators only) and Page Methods (actions/queries) live in separate packages and class files.
- **`.env` Configuration Management**: Powered by `dotenv-java` with layered precedence (`-D` JVM flags → OS env vars → `.env` → defaults).
- **Thread-Safe Parallel Execution**: `ThreadLocal<WebDriver>` factory powered by **Selenium Manager** (automatic driver resolution — no manual binary setup).
- **Cross-Browser Support**: `chrome`, `firefox`, and `edge` in both headed and headless modes.
- **Screenshot Capture & Validation**: Full-viewport screenshots, Selenium 4 element-level screenshots, multi-tab captures, PNG header integrity validation, and automatic failure screenshots embedded in ExtentReports.
- **ExtentReports HTML Reporting**: Rich self-contained HTML reports with embedded Base64 failure screenshots.
- **GitHub Actions CI/CD**: Build validation, matrix execution across browsers, scheduled nightly runs, manual dispatch filters, job summary table, and downloadable report artifacts.

## Project Structure

```text
the-internet-selenium-java/
├── .github/workflows/
│   └── selenium-ci.yml                     # CI/CD pipeline (build, matrix, summary, artifacts)
├── src/
│   ├── main/java/com/selenium/framework/
│   │   ├── config/
│   │   │   └── ConfigReader.java           # .env + env var + system property loader
│   │   ├── driver/
│   │   │   └── DriverFactory.java          # ThreadLocal WebDriver factory (Chrome/Firefox/Edge)
│   │   ├── objects/                        # Page Objects ONLY (By locators, no methods)
│   │   │   ├── LoginPageObjects.java
│   │   │   ├── SecureAreaPageObjects.java
│   │   │   ├── MultipleWindowsPageObjects.java
│   │   │   ├── NewWindowPageObjects.java
│   │   │   └── JavaScriptAlertsPageObjects.java
│   │   ├── pages/                          # Page Methods ONLY (no raw locators)
│   │   │   ├── BasePage.java
│   │   │   ├── LoginPage.java
│   │   │   ├── SecureAreaPage.java
│   │   │   ├── MultipleWindowsPage.java
│   │   │   ├── NewWindowPage.java
│   │   │   └── JavaScriptAlertsPage.java
│   │   └── utils/
│   │       ├── ScreenshotUtil.java         # Full-page, element, Base64, PNG check
│   │       ├── WaitUtil.java               # Explicit WebDriverWait helpers
│   │       └── WindowUtil.java             # Tab/window handle switching helpers
│   └── test/
│       ├── java/com/selenium/
│       │   ├── listeners/
│       │   │   ├── ExtentReportManager.java
│       │   │   └── TestListener.java       # Logging, reporting & failure screenshots
│       │   └── tests/
│       │       ├── BaseTest.java
│       │       ├── LoginLogoutTest.java
│       │       ├── MultipleTabsTest.java
│       │       ├── ScreenshotTest.java
│       │       └── JavaScriptAlertsTest.java
│       └── resources/
│           ├── testng.xml                  # Full parallel regression suite
│           └── testng-smoke.xml            # Smoke test suite
├── .env.example                            # Safe configuration template (copy to .env)
├── .gitignore
├── pom.xml
└── README.md
```

## Covered Test Cases

| Test Class | Groups | Scenarios |
| :--- | :--- | :--- |
| `LoginLogoutTest` | `smoke`, `regression`, `auth` | Valid login with `.env` credentials; full login → logout & `/secure` redirect guard; invalid username; invalid password; empty credentials |
| `MultipleTabsTest` | `smoke`, `regression`, `tabs` | Click link to open new tab & switch focus; verify new tab URL/title/heading; switch back preserving parent state; close child tab & restore count |
| `ScreenshotTest` | `smoke`, `regression`, `screenshots`, `tabs` | Full-viewport PNG capture & magic-byte validation; Selenium 4 element screenshots (login form & flash banner); distinct screenshots across parent & child tabs |
| `JavaScriptAlertsTest` | `smoke`, `regression`, `alerts` | JS Alert accept; JS Confirm accept & dismiss; JS Prompt text entry |

## Quick Start

### Prerequisites
- **Java 21+** (tested on JDK 24)
- **Maven 3.9+** (or use the included config with any Maven installation)
- Chrome, Firefox, or Edge installed locally

### 1. Configure `.env`
```bash
cp .env.example .env
```
Update values as needed:
```env
BASE_URL=https://the-internet.herokuapp.com
BROWSER=chrome
HEADLESS=false
EXPLICIT_WAIT_SECONDS=15
PAGE_LOAD_TIMEOUT_SECONDS=30
TEST_USERNAME=tomsmith
TEST_PASSWORD=SuperSecretPassword!
SCREENSHOT_DIR=target/screenshots
REPORT_DIR=target/extent-report
```

> **Note:** `.env` is gitignored and never committed. In CI, override sensitive values using **GitHub Secrets** (`TEST_USERNAME`, `TEST_PASSWORD`) and **Repository Variables** (`BASE_URL`).

### 2. Run Tests

```bash
# Full parallel regression suite (uses .env settings)
mvn test

# Run headless on a specific browser
mvn test -Dbrowser=chrome -Dheadless=true
mvn test -Dbrowser=edge -Dheadless=true
mvn test -Dbrowser=firefox -Dheadless=true

# Run smoke suite only
mvn test -DsuiteXmlFile=src/test/resources/testng-smoke.xml

# Run a single TestNG group
mvn test -Dgroups=auth
mvn test -Dgroups=tabs
mvn test -Dgroups=screenshots
mvn test -Dgroups=alerts
```

### 3. View Reports & Screenshots
- **ExtentReports HTML**: `target/extent-report/extent-report.html`
- **Surefire / TestNG Reports**: `target/surefire-reports/`
- **Captured Screenshots**: `target/screenshots/`

## CI/CD Pipeline

The workflow in [`.github/workflows/selenium-ci.yml`](.github/workflows/selenium-ci.yml) runs on:
- Every push and pull request targeting `main` / `master`
- Nightly schedule (`02:00 UTC`) across `chrome`, `firefox`, and `edge`
- Manual `workflow_dispatch` with dropdown selectors for **browser** and **test group**

Every CI run publishes a **TestNG summary table** directly on the GitHub Actions run page and uploads **ExtentReports**, **screenshots**, and **Surefire reports** as downloadable artifacts (14-day retention).

