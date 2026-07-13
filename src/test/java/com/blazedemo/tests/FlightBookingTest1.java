package com.blazedemo.tests;



import org.testng.Assert;
import org.testng.annotations.Test;

import com.blazedemo.pages.HomePage;
import com.blazedemo.utils.DriverUtility;
import com.blazedemo.utils.LoggerUtility;

public class FlightBookingTest1 extends BaseTest {

    HomePage homePage;

    @Test(priority = 1, groups = "smoke")
    public void verifyHomePage() {

        DriverUtility.getDriver().get("https://blazedemo.com/");

        LoggerUtility.info("BlazeDemo application launched.");

        homePage = new HomePage(DriverUtility.getDriver());

        Assert.assertTrue(homePage.isFromCityDropdownVisible());

        Assert.assertTrue(false, "Assertion Failed Intentionally");

        LoggerUtility.info("Home page verified successfully.");
    }
    @Test(priority = 2, groups = "functional")
    public void searchFlight() {

    	try {

    	    DriverUtility.getDriver().get("https://blazedemo.com/");

    	    LoggerUtility.info("BlazeDemo application launched.");

    	    homePage = new HomePage(DriverUtility.getDriver());

    	    homePage.searchFlight("Boston", "London");

    	    Assert.assertTrue(
    	            DriverUtility.getDriver().getTitle().contains("BlazeDemo"),
    	            "Title verification failed");

    	    LoggerUtility.info("Flight search completed successfully.");

    	} catch (AssertionError ae) {

    	    LoggerUtility.error("Assertion Failed : " + ae.getMessage());

    	    throw ae;

    	} catch (Exception e) {

    	    LoggerUtility.error("Exception : " + e.getMessage());

    	    Assert.fail("Test Failed", e);
    	}
    }
}