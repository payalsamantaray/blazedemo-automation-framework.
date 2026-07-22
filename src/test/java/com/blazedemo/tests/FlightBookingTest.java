package com.blazedemo.tests;

import com.blazedemo.pages.ConfirmationPage;
import com.blazedemo.pages.HomePage;
import com.blazedemo.pages.PurchasePage;
import com.blazedemo.pages.ReservePage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.BaseTest;

public class FlightBookingTest extends BaseTest {

    @Test(groups = "smoke" , priority = 1)
    public void verifyHomePageLoad(){
        String messgae = driver.getTitle();
        System.out.println(messgae);
        Assert.assertTrue(driver.getTitle().contains("BlazeDemo"));
    }

    @Test (groups = "functional")
    public void completeBookingTest () {
        HomePage h = new HomePage(driver);
        h.SelectCites("Boston", "New York");
        h.findFlightsButtonClick();


        ReservePage r = new ReservePage(driver);
        r.selectFirstFlight();

        PurchasePage p = new PurchasePage(driver);
        p.eneterDetails("Payal", "Mumbai", "Mumbai", "MH", "4001");
        p.chhoseCardType("American Express");
        p.enterDetails2("4111111111111111", "12", "2024", "payalpayal");
        p.clcikonSubmitButton();

    }


        @DataProvider(name = "bookingData")
        public Object[][] data() {
            return new Object[][] {
                    {
                            "Rahul Sharma", "MG Road", "Bangalore", "Karnataka", "560001",
                            "American Express", "378282246310005", "10", "2026", "Rahul Sharma"
                    },

                    {
                            "Anita Das", "Salt Lake Sector V", "Kolkata", "West Bengal", "700091",
                            "Diner's Club", "30569309025904", "08", "2028", "Anita Das"
                    }
            };
        }

    @Test(dataProvider = "bookingData", groups = "Data-driven")
    public void multipleBookings(String nam, String add, String cit, String st,
                                 String zip, String cy, String cn, String m, String year, String c) {

        HomePage h = new HomePage(driver);
        h.SelectCites("Boston", "New York");
        h.findFlightsButtonClick();

        ReservePage r = new ReservePage(driver);
        r.selectFirstFlight();

        PurchasePage p = new PurchasePage(driver);
        p.eneterDetails(nam, add, cit, st, zip);
        p.chhoseCardType(cy);
        p.enterDetails2(cn, m, year, c);
        p.clcikonSubmitButton();


        ConfirmationPage ca = new ConfirmationPage(driver);
        String confirmationmessage = ca.getConfirmationMessage();
        Assert.assertTrue(confirmationmessage.contains("Thank you for your purchase today!"));
    }

    @Test(groups = "negative")
    public void blankCardTest() {

        HomePage hp = new HomePage(driver);
        hp.SelectCites("Boston", "New York");
        hp.findFlightsButtonClick();

        new ReservePage(driver).selectFirstFlight();

        PurchasePage pp = new PurchasePage(driver);
        pp.eneterDetails("Payal", "Addr", "City", "State", "123456");
        pp.clcikonSubmitButton();

        Assert.assertFalse(new ConfirmationPage(driver).isBookingSuccessful());
    }

    }


