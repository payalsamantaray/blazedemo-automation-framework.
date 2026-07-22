package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {

    WebDriver driver;

    public HomePage (WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy (name = "fromPort")
    WebElement selectFromCity;

    @FindBy (name = "toPort")
    WebElement selectToCity;

    @FindBy (xpath = "//input[@type=\"submit\"]")
    WebElement findFlightButtons;


    public void SelectCites (String from, String to){
     Select fromDropdown = new Select(selectFromCity);
     fromDropdown.selectByVisibleText(from);

     Select toDropdown = new Select(selectToCity);
     toDropdown.selectByVisibleText(to);
    }

    public void findFlightsButtonClick (){
        findFlightButtons.click();
    }
}
