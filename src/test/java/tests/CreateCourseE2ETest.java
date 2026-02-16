package tests;

import java.time.LocalDateTime;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import pages.AdminDashboardPage;
import pages.CourseCreationPage;
import pages.CourseDescriptionPage;
import pages.CoursesListPage;
import pages.LoginPage;
import pages.RelatedDatesPage3;

@Listeners(listeners.TestListener.class)
@Epic("EP-210 Course Management Module")
@Feature("Create Live Course and Validate Enrollment Visibility")
public class CreateCourseE2ETest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(CreateCourseE2ETest.class);
    
    private String courseTitle;

    @BeforeMethod
    @Step("Setup browser and navigate to application")
    public void setupTest() {
    	 driver.get("https://alaa-academy.classera.com/login");
        courseTitle = "AutomationCourse_" + System.currentTimeMillis();
        logger.info("Browser launched successfully.");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("As an admin, I want to create a live course and validate creation successfully")
    @Link(name = "Course Management", 
          url = "https://alaa-academy.classera.com/admin-courses")
    public void CreateGeneralLiveCourse() throws InterruptedException {

        logger.info("Starting Course Creation E2E Test.");

        loginAsAdmin();
        createLiveCourse();
        validateCourseCreationSuccess();
        clearCache();     
    }

    @Step("Login as Admin")
    public void loginAsAdmin() {
        logger.info("Logging in as Admin.");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("a.Abdelaal2@classera.com", "123456Aa#");
    }

    @Step("Create General Live Course with hidden enrollment button")
    public void createLiveCourse() throws InterruptedException {

        logger.info("Navigating to Course Creation Page.");
        System.out.println("Navigating to Course Creation Page.");
        
        AdminDashboardPage HomePage = new AdminDashboardPage(driver);
        HomePage.openCourses();
        
        CoursesListPage coursesPage = new CoursesListPage(driver);
        coursesPage.clickCreateCourse();
        
        CourseCreationPage creationPage = new CourseCreationPage(driver);
        creationPage.selectGeneralLiveCourse();
        creationPage.enterTitle(courseTitle);
        creationPage.selectCategory();
        creationPage.selectTrainer();
        creationPage.hideEnrollmentButton();
        creationPage.clickNext();

        logger.info("Entering short description.");
        System.out.println("Navigating to Course Description Page.");

        CourseDescriptionPage descPage = new CourseDescriptionPage(driver);
        descPage.enterShortDescription("Automation Test Course");
        descPage.clickNext();

        logger.info("Entering course and registration dates.");

        RelatedDatesPage3 datesPage = new RelatedDatesPage3(driver);   
        datesPage.setRegistrationDates(
            LocalDateTime.now().plusDays(1).plusHours(1), 
            LocalDateTime.now().plusDays(8).plusHours(1)
        );
        datesPage.setCourseDates(
            LocalDateTime.now().plusDays(2).plusHours(1), 
            LocalDateTime.now().plusDays(9).plusHours(3)
        );
        datesPage.clickCreate();
    }

    @Step("Validate course creation success message")
    public void validateCourseCreationSuccess() {
    	RelatedDatesPage3 datesPage = new RelatedDatesPage3(driver);
    	datesPage.verifyCourseCreatedSuccessfully();
    	logger.info("Course created successfully");
    }

    @Step("clear cache")
    public void clearCache() {
        logger.info("Clearing session and switching user.");
        driver.manage().deleteAllCookies();
        driver.navigate().refresh();

    }

}
