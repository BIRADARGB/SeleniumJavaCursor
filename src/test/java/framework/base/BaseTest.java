package framework.base;

import com.aventstack.extentreports.ExtentTest;
import framework.config.ConfigReader;
import framework.driver.DriverFactory;
import framework.reports.ExtentReportManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public abstract class BaseTest {

    protected WebDriver driver;
    protected ExtentTest extentTest;

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.getBaseUrl());

        String testName = method.getName();
        String description = "";
        Test testAnnotation = method.getAnnotation(Test.class);
        if (testAnnotation != null) {
            description = testAnnotation.description();
        }

        if (description != null && !description.isEmpty()) {
            extentTest = ExtentReportManager.createTest(testName, description);
        } else {
            extentTest = ExtentReportManager.createTest(testName);
        }

        extentTest.info("Navigated to: " + ConfigReader.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            DriverFactory.quitDriver();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownSuite() {
        ExtentReportManager.flush();
    }
}

