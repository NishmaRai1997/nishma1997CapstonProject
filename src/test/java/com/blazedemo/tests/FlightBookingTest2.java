package com.blazedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.blazedemo.pages.HomePage;
import com.blazedemo.pages.PurchasePage;
import com.blazedemo.pages.ReservePage;
import com.blazedemo.utils.DriverUtility;
import com.blazedemo.utils.LoggerUtility;

public class FlightBookingTest2 extends BaseTest {

    HomePage homePage;
    ReservePage reservePage;
    PurchasePage purchasePage;

    // Blank credit card @Negative
    @Test(priority = 1, groups = "negative")
    public void testCase1() {

        DriverUtility.getDriver().get("https://blazedemo.com");

        LoggerUtility.info("Executing Test Case 1 - Blank Credit Card");

        homePage = new HomePage(DriverUtility.getDriver());
        homePage.searchFlight("Boston", "London");

        reservePage = new ReservePage(DriverUtility.getDriver());
        reservePage.chooseFlight();

        purchasePage = new PurchasePage(DriverUtility.getDriver());

        purchasePage.enterName("John Doe");
        purchasePage.enterAddress("Bangalore");
        purchasePage.enterCity("Bangalore");
        purchasePage.enterState("Karnataka");
        purchasePage.enterZipCode("560001");
        purchasePage.selectCardType("Visa");
        purchasePage.enterCreditCardNumber("");
        purchasePage.enterCreditCardMonth("12");
        purchasePage.enterCreditCardYear("2028");
        purchasePage.enterNameOnCard("John Doe");
        purchasePage.clickPurchaseFlight();

        Assert.assertTrue(
                DriverUtility.getDriver().getPageSource().contains("Thank you for your purchase today!"));

        LoggerUtility.info("Test Case 1 Completed");
    }

    // Invalid credit card characters @Negative
    @Test(priority = 2, groups = "negative")
    public void testCase2() {

        DriverUtility.getDriver().get("https://blazedemo.com");

        LoggerUtility.info("Executing Test Case 2 - Invalid Credit Card");

        homePage = new HomePage(DriverUtility.getDriver());
        homePage.searchFlight("Boston", "London");

        reservePage = new ReservePage(DriverUtility.getDriver());
        reservePage.chooseFlight();

        purchasePage = new PurchasePage(DriverUtility.getDriver());

        purchasePage.enterName("John Doe");
        purchasePage.enterAddress("Bangalore");
        purchasePage.enterCity("Bangalore");
        purchasePage.enterState("Karnataka");
        purchasePage.enterZipCode("560001");
        purchasePage.selectCardType("Visa");
        purchasePage.enterCreditCardNumber("abcd@123");
        purchasePage.enterCreditCardMonth("12");
        purchasePage.enterCreditCardYear("2028");
        purchasePage.enterNameOnCard("John Doe");
        purchasePage.clickPurchaseFlight();

        Assert.assertTrue(
                DriverUtility.getDriver().getPageSource().contains("Thank you for your purchase today!"));

        LoggerUtility.info("Test Case 2 Completed");
    }

    // Same departure and destination city @Negative
    @Test(priority = 3, groups = "negative")
    public void testCase3() {

        DriverUtility.getDriver().get("https://blazedemo.com");

        LoggerUtility.info("Executing Test Case 3 - Same Departure and Destination");

        homePage = new HomePage(DriverUtility.getDriver());
        homePage.searchFlight("Boston", "Boston");

        Assert.assertTrue(
                DriverUtility.getDriver().getTitle().contains("BlazeDemo"));

        LoggerUtility.info("Test Case 3 Completed");
    }
}

	

	

