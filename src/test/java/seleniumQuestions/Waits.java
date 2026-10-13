package seleniumQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Waits extends BaseClass{

    @Test
    void dynamicWait(){
        WebElement Status = driver.findElement(By.xpath("//span[contains(@class, \"status-value\")]"));
        Assert.assertEquals(Status.getText().trim(), "Idle");
        driver.findElement(By.cssSelector("button[data-testid='dw-trigger-status']")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.textToBe(By.xpath("//span[contains(@class, \"status-value\")]"), "Done"));
        Assert.assertEquals(Status.getText().trim(), "Done");

    }
}
