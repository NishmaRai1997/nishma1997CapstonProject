package com.blazedemo.tests;

import java.time.Duration;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.blazedemo.utils.DriverUtility;
import com.blazedemo.utils.LoggerUtility;

public class BaseTest {

    @BeforeMethod
    public void setUp() {

        DriverUtility.driverInit();

        DriverUtility.getDriver().manage().window().maximize();
        DriverUtility.getDriver().manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        LoggerUtility.info("Chrome Browser Launched Successfully.");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (DriverUtility.getDriver() != null) {

            LoggerUtility.info("Browser Closed Successfully.");

            DriverUtility.quitDriver();
        }
    }
}