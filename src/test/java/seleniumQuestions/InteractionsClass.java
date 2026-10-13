package seleniumQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class InteractionsClass extends BaseClass {

    @Test
    void hoverToElement(){
        Actions actions = new Actions(driver);
        WebElement tabsAndWindows = driver.findElement(By.xpath("//a[@data-testid=\"new-practice-card-tabs-windows\"]"));
        actions.moveToElement(tabsAndWindows)
                .perform();
        //actions.contextClick(tabsAndWindows).perform();
        //WebElement alertsAndDialogues = driver.findElement(By.xpath("//a[@data-testid=\"new-practice-card-alerts-dialogs\"]"));
        actions.doubleClick(tabsAndWindows);
    }
}
