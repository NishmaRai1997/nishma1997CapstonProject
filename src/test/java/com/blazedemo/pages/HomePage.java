package com.blazedemo.pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage {

    WebDriver driver;

    // Locators
    private By fromCityDropdown = By.name("fromPort");
    private By toCityDropdown = By.name("toPort");
    private By findFlightsButton = By.xpath("//input[@value='Find Flights']");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Verify From City Dropdown
    public boolean isFromCityDropdownVisible() {
        return driver.findElement(fromCityDropdown).isDisplayed();
    }

    // Verify To City Dropdown
    public boolean isToCityDropdownVisible() {
        return driver.findElement(toCityDropdown).isDisplayed();
    }

    // Select Departure City
    public void selectFromCity(String fromCity) {
        Select select = new Select(driver.findElement(fromCityDropdown));
        select.selectByVisibleText(fromCity);
    }

    // Select Destination City
    public void selectToCity(String toCity) {
        Select select = new Select(driver.findElement(toCityDropdown));
        select.selectByVisibleText(toCity);
    }

    // Click Find Flights
    public void clickFindFlights() {
        driver.findElement(findFlightsButton).click();
    }

    // Search Flight
    public void searchFlight(String fromCity, String toCity) {
        selectFromCity(fromCity);
        selectToCity(toCity);
        clickFindFlights();
    }
}