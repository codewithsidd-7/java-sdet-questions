package seleniumQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class ShadowDom extends BaseClass {

    @Test(priority = 1)
    void clickShadowDomButton() {
        driver.findElement(By.xpath("//div[@data-testid=\"shadow-host-basic\"]"))
                .getShadowRoot().
                findElement(By.cssSelector("button[data-testid='shadow-btn-basic']")).click();
    }

    @Test(priority = 2)
    void clickNestedShadowDomButton() {
        WebElement shadowDiv = driver.findElement(
                By.cssSelector("div[data-testid='shadow-outer-host']"));

        WebElement innerShadowDiv = shadowDiv.getShadowRoot().findElement(
                By.cssSelector("div.shadow-inner-host"));

        innerShadowDiv.getShadowRoot()
                .findElement(By.cssSelector("button[data-testid='shadow-inner-btn']"))
                .click();
    }


}
