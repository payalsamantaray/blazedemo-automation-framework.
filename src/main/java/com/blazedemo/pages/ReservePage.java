package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ReservePage {

    WebDriver driver;

    public ReservePage (WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy (xpath = "//input[@type=\"submit\"]")
    List <WebElement> chooseFlight;


    public void selectFirstFlight (){
        chooseFlight.get(2).click();
    }
}
