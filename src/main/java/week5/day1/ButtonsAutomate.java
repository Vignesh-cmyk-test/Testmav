package week5.day1;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ButtonsAutomate extends Baseclass {

    @Test(retryAnalyzer = retry.RetryAnalyzer.class)
    public void automatebuttons() {
      //  startTest("automatebuttons");
        logInfo("Navigating to Buttons section");
        driver.findElement(By.xpath("//span[text()='Buttons']")).click();

        Actions mouse = new Actions(driver);
        WebElement dbl = driver.findElement(By.id("doubleClickBtn"));
        mouse.doubleClick(dbl).perform();
        logPass("Double-click performed");

        WebElement right = driver.findElement(By.id("rightClickBtn"));
        mouse.contextClick(right).perform();
        logPass("Right-click performed");
    }
}
