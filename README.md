Hybrid Framework - Selenium (Java) + TestNG + ExtentReports + Allure + Log4j2
==============================================================================

How to run locally:
1. Ensure Java 11+ and Maven are installed.
2. Update `config/config.properties` if needed.
3. Run: `mvn clean test`
4. Extent report: open `reports/extent-report.html` after the run.
5. Allure: `allure serve target/allure-results` (Allure CLI required).

Contents:
- DriverManager (ThreadLocal WebDriver)
- BaseTest (setup/teardown)
- ConfigReader
- RetryAnalyzer
- ScreenshotUtil
- ExtentManager + TestListener (attaches screenshots to Extent and Allure)
- Page Objects: LoginPage, HomePage
- Tests: LoginTest, TitleTest
- log4j2.xml (logging)
- testng.xml
