package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class PurchasePage {

    WebDriver driver;

    public PurchasePage (WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy (id = "inputName")
    WebElement name;

    @FindBy (name = "address")
    WebElement addressName;

    @FindBy (id = "city")
    WebElement cityName;

    @FindBy (id = "state")
    WebElement stateName;

    @FindBy (id="zipCode")
    WebElement zipCode;

    @FindBy (name = "cardType")
     WebElement cardType;

    @FindBy (name = "creditCardNumber")
    WebElement creditCardNumber;

    @FindBy (name="creditCardMonth")
    WebElement creditCardMonth;

    @FindBy (name = "creditCardYear")
    WebElement creditCardYear;

    @FindBy(id = "nameOnCard")
    WebElement nameOnCard;

    @FindBy(name = "rememberMe")
    WebElement checkbox;

    @FindBy (css = "input[type=\"submit\"]")
    WebElement submitButton;


    public void eneterDetails (String n, String add, String city, String state, String zCode){
       name.sendKeys(n);
       addressName.sendKeys(add);
       cityName.sendKeys(city);
       stateName.sendKeys(state);
       zipCode.sendKeys(zCode);
    }

    public void chhoseCardType (String cardtype){
        Select card = new Select(cardType);
        card.selectByVisibleText(cardtype);
    }

    public void enterDetails2 (String crNumber, String crMonth, String crYear, String nameOncr){
        creditCardNumber.sendKeys(crNumber);
        creditCardMonth.sendKeys(crMonth);
        creditCardYear.sendKeys(crYear);
        nameOnCard.sendKeys(nameOncr);
    }

    public void clcikonSubmitButton(){
        checkbox.click();
        submitButton.click();
    }

}

