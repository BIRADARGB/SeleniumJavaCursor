package framework.listeners;

import com.aventstack.extentreports.ExtentTest;
import framework.reports.ExtentReportManager;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        
        if (description != null && !description.isEmpty()) {
            ExtentReportManager.createTest(testName, description);
        } else {
            ExtentReportManager.createTest(testName);
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.pass("Test passed: " + result.getMethod().getMethodName());
        }
        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.fail("Test failed: " + result.getMethod().getMethodName());
            test.fail(result.getThrowable());
        }
        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.skip("Test skipped: " + result.getMethod().getMethodName());
            if (result.getThrowable() != null) {
                test.skip(result.getThrowable());
            }
        }
        ExtentReportManager.removeTest();
    }
}
