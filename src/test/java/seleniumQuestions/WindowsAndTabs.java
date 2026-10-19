package seleniumQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class WindowsAndTabs extends BaseClass {


    @Test
    void openNewTab() {
        String currentTab = driver.getWindowHandle();
        System.out.println(currentTab);

        WebElement tab1 = driver.findElement(By.id("tw-tab-a"));
        tab1.click();


        WebElement tab2 = driver.findElement(By.id("tw-tab-b"));
        tab2.click();


        WebElement tab3 = driver.findElement(By.id("tw-tab-c"));
        tab3.click();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.numberOfWindowsToBe(4));

        Set<String> allTabs = driver.getWindowHandles();
        List<String> tabs = new ArrayList<>(allTabs);

        driver.switchTo().window(tabs.get(0));
        System.out.println(driver.getTitle());







       // Set<String> allTabs = driver.getWindowHandles();
        System.out.println(allTabs);


    }
}
