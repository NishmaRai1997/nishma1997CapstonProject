package com.blazedemo.listeners;





import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.blazedemo.tests.BaseTest;
import com.blazedemo.utils.DriverUtility;
import com.blazedemo.utils.ExtentManager;
import com.blazedemo.utils.LoggerUtility;
import com.blazedemo.utils.screenShotUtil;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentManager.getReport();
    private static ExtentTest test;

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Execution Started");
        LoggerUtility.info("Execution Started");
    }

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(result.getMethod().getMethodName());

        LoggerUtility.info(result.getMethod().getMethodName() + " Started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("Test Passed");

        LoggerUtility.info(result.getMethod().getMethodName() + " Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.fail(result.getThrowable());

        LoggerUtility.error("Test Failed : " + result.getThrowable().getMessage());

        try {

            String screenshotPath = screenShotUtil.captureScreenshot(
                    DriverUtility.getDriver(),
                    result.getMethod().getMethodName());

            test.addScreenCaptureFromPath(screenshotPath);

            LoggerUtility.info("Screenshot captured successfully.");

        } catch (IOException e) {

            LoggerUtility.error("Screenshot capture failed : " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.skip("Test Skipped");

        LoggerUtility.warn(result.getMethod().getMethodName() + " Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        System.out.println("Generating Extent Report...");

        extent.flush();

        LoggerUtility.info("Execution Finished");
    }
}