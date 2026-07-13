package com.blazedemo.tests;

	

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.blazedemo.pages.HomePage;
import com.blazedemo.pages.PurchasePage;
import com.blazedemo.pages.ReservePage;
import com.blazedemo.utils.DriverUtility;
import com.blazedemo.utils.LoggerUtility;

public class FlightBookingTest3 extends BaseTest {

    HomePage homePage;
    ReservePage reservePage;
    PurchasePage purchasePage;

    // Multiple bookings with different data sets @Data-driven
    @Test(dataProvider = "bookingData", groups = "datadriven")
    public void testCase4(String fromCity, String toCity, String name,
                          String address, String city, String state,
                          String zipCode, String cardType,
                          String cardNumber, String month,
                          String year, String nameOnCard) {

        DriverUtility.getDriver().get("https://blazedemo.com");

        LoggerUtility.info("Executing Data Driven Test");

        homePage = new HomePage(DriverUtility.getDriver());
        homePage.searchFlight(fromCity, toCity);

        reservePage = new ReservePage(DriverUtility.getDriver());
        reservePage.chooseFlight();

        purchasePage = new PurchasePage(DriverUtility.getDriver());

        purchasePage.enterName(name);
        purchasePage.enterAddress(address);
        purchasePage.enterCity(city);
        purchasePage.enterState(state);
        purchasePage.enterZipCode(zipCode);
        purchasePage.selectCardType(cardType);
        purchasePage.enterCreditCardNumber(cardNumber);
        purchasePage.enterCreditCardMonth(month);
        purchasePage.enterCreditCardYear(year);
        purchasePage.enterNameOnCard(nameOnCard);
        purchasePage.clickPurchaseFlight();

        Assert.assertTrue(
                DriverUtility.getDriver().getPageSource()
                        .contains("Thank you for your purchase today!"));

        LoggerUtility.info("Booking completed successfully.");
    }

    @DataProvider(name = "bookingData")
    public Object[][] bookingData() {

        return new Object[][] {

                { "Boston", "London",
                        "John Doe", "MG Road", "Bangalore", "Karnataka",
                        "560001", "Visa", "4111111111111111",
                        "12", "2028", "John Doe" },

                { "Paris", "Rome",
                        "David", "Church Street", "Mumbai", "Maharashtra",
                        "400001", "American Express", "5555555555554444",
                        "10", "2027", "David" },

                { "Mexico City", "Berlin",
                        "Robert", "Main Road", "Chennai", "Tamil Nadu",
                        "600001", "Diner's Club", "30569309025904",
                        "08", "2029", "Robert" }

        };
    }
}
