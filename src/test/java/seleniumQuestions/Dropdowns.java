package seleniumQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.List;

public class Dropdowns extends BaseClass{

    @Test
    void selectDropdown(){
        WebElement selectElement = driver.findElement(By.id("fruitSelect"));
        Select select = new Select(selectElement);
        select.selectByValue("banana");
        select.selectByVisibleText("Apple");
        select.selectByIndex(3);
    }

    @Test
    void getAllOptions(){
        WebElement dropdown = driver.findElement(By.id("languageSelect"));
        Select select = new Select(dropdown);
        List<WebElement> options = select.getOptions();

        for (int i=0;i<options.size();i++){
            System.out.println(options.get(i).getText());
        }

    }


}
