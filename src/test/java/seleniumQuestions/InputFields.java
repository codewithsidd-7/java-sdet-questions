package seleniumQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.Assert;

import javax.swing.*;

public class InputFields extends BaseClass {

    @Test
    void typeAMovieName() {
        WebElement inputFeild = driver.findElement(By.id("movieNameInput"));
        WebElement submitbtn = driver.findElement(By.xpath("//button[@id=\"submitMovieBtn\"]"));
        String movieName = "Interstellar";
        inputFeild.clear();
        inputFeild.sendKeys(movieName);
        submitbtn.click();
        String actualName = driver.findElement(By.xpath("//span[@id=\"result-s01\"]")).getText();
        Assert.assertEquals(actualName, "You entered: " + movieName);
    }
    @Test
    void appendTextAndPressTab(){
        WebElement inputfield = driver.findElement(By.id("appendInput"));
        inputfield.click();
        String txtname = inputfield.getAttribute("value");
        inputfield.sendKeys(Keys.TAB);
        String actualTxt = driver.findElement(By.xpath("//span[@id = \"result-s02\"]")).getText();
        Assert.assertEquals(actualTxt,"Current value: " +txtname);

    }
}
