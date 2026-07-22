package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmationPage {

    WebDriver driver;

    public ConfirmationPage (WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy (xpath = "/html/body/div[2]/div/h1")
    WebElement confirmationMessage;

    public String getConfirmationMessage (){
        return confirmationMessage.getText();
    }

    public boolean isBookingSuccessful() {
        try {
            return confirmationMessage.getText()
                    .contains("Thank you for your purchase!");
        } catch (Exception e) {
            return false;
        }
    }

}
