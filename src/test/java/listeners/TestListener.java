package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        Object currentClass = result.getInstance();
        BaseTest baseTest = (BaseTest) currentClass;

        String testName = result.getName();

        ScreenshotUtil.captureScreenshot(baseTest.driver, testName);

        System.out.println("Screenshot captured for failed test: " + testName);
    }
}