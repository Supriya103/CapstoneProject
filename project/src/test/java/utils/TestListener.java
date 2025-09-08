package utils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import tests.BaseTest;

public class TestListener implements ITestListener{

	private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test Passed ");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // Get driver from BaseTest instance
        WebDriver driver = ((BaseTest) result.getInstance()).getDriver();

        // Capture screenshot
        String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName());

        // Log failure + screenshot
        test.get().log(Status.FAIL, "Test Failed ");
        test.get().log(Status.FAIL, result.getThrowable());
        try {
            test.get().addScreenCaptureFromPath(screenshotPath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "Test Skipped ");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();  // Generate the report at the end
    }
}
