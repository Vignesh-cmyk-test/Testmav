package week5.day1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckboxAutomate extends Baseclass{

	//@Test(groups = "sanity", dependsOnGroups="smoke")
	
	//@Test (dependsOnMethods = {"week5.day1.TextboxAutomate.automatetextbox", "week5.day1.ButtonsAutomate.automatebuttons"})
	public  void automatecheckbox() {
		// TODO Auto-generated method stub
		
		/*  Major dependencies
		 * 1. WebDriver Manager
		 * 2. Selenium dependency 
		 * 
		 * WebDriver Manager
		 * 1. Chrome
		 * 2. Safari
		 * 3. Edge
		 * 4. Internet explorer 
		 * 5. Firefox 
		 */
		
		
		 
		//Click checkbox
		 driver.findElement(By.xpath("//span[text()='Check Box']")).click();
		 
		 driver.findElement(By.xpath("//button[@title='Expand all']")).click();
		 
		 //Scroll to the element
		 
		 WebElement angularbutton = driver.findElement(By.xpath("//span[text()='Angular']"));
		 
		 JavascriptExecutor jsscroll = (JavascriptExecutor) driver;
		 
		 jsscroll.executeScript("arguments[0].scrollIntoView(true);", angularbutton); 
		 
		 //Click Notes check box
		 driver.findElement(By.xpath("//span[text()='Notes']")).click();
		 
		 driver.findElement(By.xpath("//span[text()='React']")).click();
		 
		 driver.findElement(By.xpath("//span[text()='Angular']")).click();
		 
		 //print all the checked box
		 		 
		 List<WebElement> elements = driver.findElements(By.xpath("//div[@id='result']//span[@class='text-success']"));
		 
		 for (WebElement webElement : elements) {
			 
			 String text = webElement.getText();
			 
			 System.out.println("Selected check boxes:" + text);
			 
			
			
		}
			
		}
 
	}


