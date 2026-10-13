package seleniumQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class iFrames extends BaseClass {

    @Test(priority = 1)
    void basicIframe() {
        WebElement frame = driver.findElement(By.xpath("//iframe[@title=\"Basic Iframe\"]"));
        driver.switchTo().frame(frame);
        driver.findElement(By.xpath("//input[@id=\"iframe-name-input\"]")).sendKeys("Sidd");
        driver.switchTo().defaultContent();
        WebElement heading = driver.findElement(By.xpath("//h1[text()=\"How to Handle iFrames in Selenium and Playwright\"]"));
        Assert.assertTrue(heading.isDisplayed());
    }

    @Test(priority = 2)
    void nestedIframes() {
        WebElement outerFrame = driver.findElement(By.xpath("//iframe[@data-testid=\"iframe-outer\"]"));
        driver.switchTo().frame(outerFrame);
        WebElement innerFrame = driver.findElement(By.name("inner-frame"));
        driver.switchTo().frame(innerFrame);
        driver.findElement(By.id("inner-secret-input")).sendKeys("Inside Inner Frame");
        driver.switchTo().parentFrame();
        Assert.assertTrue(driver.findElement(By.xpath("//p[text()=\"Outer Frame — contains Inner Frame below\"]")).isDisplayed());
    }

    @Test(priority = 3)
    void dynamicWaitInsideIframe() {
        driver.switchTo().defaultContent();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By frameLocator = By.cssSelector("iframe[data-testid='iframe-dynamic']");
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameLocator));

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dyn-input")));
        input.sendKeys("12345");

        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.className("dyn-btn")));
        button.click();

        driver.switchTo().defaultContent();
    }


}



