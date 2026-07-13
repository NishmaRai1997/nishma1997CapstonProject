package com.blazedemo.pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReservePage {

    WebDriver driver;

    // Locator
    private By chooseFlightButton = By.xpath("(//input[@value='Choose This Flight'])[1]");

    // Constructor
    public ReservePage(WebDriver driver) {
        this.driver = driver;
    }

    // Click on first available flight
    public void chooseFlight() {
        driver.findElement(chooseFlightButton).click();
    }

    // Verify Reserve Flights page
    public boolean isReservePageDisplayed() {
        return driver.getTitle().contains("BlazeDemo");
    }
}