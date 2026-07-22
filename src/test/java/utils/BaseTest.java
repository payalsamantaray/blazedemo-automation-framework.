package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;

public class BaseTest {


    public WebDriver driver;
    @BeforeMethod(alwaysRun = true)
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://blazedemo.com");
    }

    @AfterMethod (alwaysRun = true)
        public void tearDown(ITestResult result) throws Exception {
            if (result.getStatus() == ITestResult.FAILURE)
                ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE)
                        .renameTo(new File("fail.png"));
            driver.quit();
        }

    }


