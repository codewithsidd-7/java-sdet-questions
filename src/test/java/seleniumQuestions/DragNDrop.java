package seleniumQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import javax.print.DocFlavor;
import java.util.List;

public class DragNDrop extends BaseClass {


    @Test
    void drapNDropEasy() {
        Actions actions = new Actions(driver);
        WebElement source = driver.findElement(By.xpath("//div[@data-testid = \"dd-item\"]"));
        WebElement target = driver.findElement(By.xpath("//div[@data-testid = \"dd-drop-zone\"]"));

        actions.dragAndDrop(source, target).perform();
    }

    @Test
    void dropInZones() {
        Actions actions = new Actions(driver);
        List<WebElement> source = driver.findElements(By.xpath("//div[@data-card-id=\"card-1\"]"));
        List<WebElement> target = driver.findElements(By.xpath("//div[@data-zone-id=\"zone-a\"]"));


        actions.clickAndHold(source.get(0))
                .moveToElement(target.get(0))
                .release().perform();


    }
}
