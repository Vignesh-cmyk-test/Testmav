package week5.day1;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TextboxAutomate extends Baseclass {

	@Test(retryAnalyzer = retry.RetryAnalyzer.class)
    public void automatetextbox() {
		 // startTest("Text buttons");
        logInfo("Clicking Text Box card");
      //  driver.findElement(By.className("card-up")).click();
        driver.findElement(By.id("item-0")).click();

        String text = driver.findElement(By.className("text-center")).getText();
        if (text.equals("Text Box")) {
            logPass("Landed on text box page successfully");
        } else {
            logFail("Incorrect page");
        }

        driver.findElement(By.xpath("//input[@placeholder='Full Name']")).sendKeys("Vignesh");
        driver.findElement(By.id("userEmail")).sendKeys("Vignesh@gmail.com");
        driver.findElement(By.xpath("//textarea[@placeholder='Current Address']")).sendKeys("Chennai");
        driver.findElement(By.id("permanentAddress")).sendKeys("Chennai");
        driver.findElement(By.id("submit")).click();

        logInfo("Form filled and submitted");
    }
}
