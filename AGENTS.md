# CreateCourse Repository - Agent Guidance

## Test Execution
- Run all tests: `mvn test`
- Tests use TestNG with Allure reporting
- Credentials hardcoded in CreateCourseE2ETest.java:62

## Project Structure
- Maven layout: src/main/java (page objects), src/test/java (tests)
- Page Object Model pattern
- BaseTest.java: WebDriver setup/teardown with ChromeDriver
- testng.xml: TestNG configuration

## Key Commands
- Clean install: `mvn clean install`
- Generate Allure report: `allure serve allure-results`
- Clear Allure results: `rm -rf allure-results/*`

## Framework Notes
- Selenium 4.40.0
- WebDriverManager handles ChromeDriver binary
- Log4j2 logging (src/test/java/log4j2.xml)
- Tests extend BaseTest for WebDriver initialization

## Common Gotchas
- Tests require network access to https://alaa-academy.classera.com
- Hardcoded credentials may expire
- Chrome browser must be installed locally
- Allure results accumulate in allure-results directory