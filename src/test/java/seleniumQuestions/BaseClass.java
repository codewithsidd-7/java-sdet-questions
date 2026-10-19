package seleniumQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {
    WebDriver driver;

    @BeforeClass
    void setup() {
        driver = new ChromeDriver();
        driver.get("https://qaplayground.com/practice/tabs-windows");
        driver.manage().window().fullscreen();
       // Assert.assertTrue(driver.findElement(By.xpath("//h1[text()='Input Field Automation Practice']"))
               // .isDisplayed());
    }
//    @AfterClass
//    void tearDown(){
//        driver.quit();
//
//    }
}
