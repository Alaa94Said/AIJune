package listeners;

import base.BaseTest;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.ByteArrayInputStream;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("========== Test Suite Started: " + context.getName() + " ==========");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("========== Test Suite Finished: " + context.getName() + " ==========");
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println(">>> Test Started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println(">>> Test Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println(">>> Test Failed: " + result.getMethod().getMethodName());
        System.out.println("Reason: " + result.getThrowable());

        // Screenshot functionality disabled
        // Object currentClass = result.getInstance();
        // WebDriver driver = ((BaseTest) currentClass).getDriver();
        // 
        // if (driver != null) {
        //     attachScreenshot(driver);
        // }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println(">>> Test Skipped: " + result.getMethod().getMethodName());
    }

    // ===============================
    // Screenshot Attachment Method (Disabled)
    // ===============================

    // private void attachScreenshot(WebDriver driver) {
    //     byte[] screenshot = ((TakesScreenshot) driver)
    //             .getScreenshotAs(OutputType.BYTES);
    //
    //     Allure.addAttachment("Failure Screenshot",
    //             new ByteArrayInputStream(screenshot));
    // }
}