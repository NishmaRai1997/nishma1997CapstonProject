package com.blazedemo.pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class PurchasePage {

    WebDriver driver;

    // Locators
    private By name = By.id("inputName");
    private By address = By.id("address");
    private By city = By.id("city");
    private By state = By.id("state");
    private By zipCode = By.id("zipCode");
    private By cardType = By.id("cardType");
    private By creditCardNumber = By.id("creditCardNumber");
    private By creditCardMonth = By.id("creditCardMonth");
    private By creditCardYear = By.id("creditCardYear");
    private By nameOnCard = By.id("nameOnCard");
    private By purchaseFlightButton = By.xpath("//input[@value='Purchase Flight']");

    // Constructor
    public PurchasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterName(String passengerName) {
        driver.findElement(name).clear();
        driver.findElement(name).sendKeys(passengerName);
    }

    public void enterAddress(String passengerAddress) {
        driver.findElement(address).clear();
        driver.findElement(address).sendKeys(passengerAddress);
    }

    public void enterCity(String passengerCity) {
        driver.findElement(city).clear();
        driver.findElement(city).sendKeys(passengerCity);
    }

    public void enterState(String passengerState) {
        driver.findElement(state).clear();
        driver.findElement(state).sendKeys(passengerState);
    }

    public void enterZipCode(String passengerZipCode) {
        driver.findElement(zipCode).clear();
        driver.findElement(zipCode).sendKeys(passengerZipCode);
    }

    public void selectCardType(String card) {
        Select select = new Select(driver.findElement(cardType));
        select.selectByVisibleText(card);
    }

    public void enterCreditCardNumber(String cardNumber) {
        driver.findElement(creditCardNumber).clear();
        driver.findElement(creditCardNumber).sendKeys(cardNumber);
    }

    public void enterCreditCardMonth(String month) {
        driver.findElement(creditCardMonth).clear();
        driver.findElement(creditCardMonth).sendKeys(month);
    }

    public void enterCreditCardYear(String year) {
        driver.findElement(creditCardYear).clear();
        driver.findElement(creditCardYear).sendKeys(year);
    }

    public void enterNameOnCard(String cardHolderName) {
        driver.findElement(nameOnCard).clear();
        driver.findElement(nameOnCard).sendKeys(cardHolderName);
    }

    public void clickPurchaseFlight() {
        driver.findElement(purchaseFlightButton).click();
    }

    public void completeBooking(String passengerName,
                                String passengerAddress,
                                String passengerCity,
                                String passengerState,
                                String passengerZipCode,
                                String card,
                                String cardNumber,
                                String month,
                                String year,
                                String cardHolderName) {

        enterName(passengerName);
        enterAddress(passengerAddress);
        enterCity(passengerCity);
        enterState(passengerState);
        enterZipCode(passengerZipCode);
        selectCardType(card);
        enterCreditCardNumber(cardNumber);
        enterCreditCardMonth(month);
        enterCreditCardYear(year);
        enterNameOnCard(cardHolderName);
        clickPurchaseFlight();
    }
}


