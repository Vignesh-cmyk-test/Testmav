package week5.day1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutomateRadiobutton {

	public static void main(String[] args) {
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
		
		//Precondition 1 - To call a WebDriver
		 WebDriverManager.chromedriver().setup();
		 
		// WebDriverManager.edgedriver().setup();
		 
		//Precondition 2 - Call a chromedriver 
		 ChromeDriver driver = new ChromeDriver();
		 
		 //open a browser with url
		 driver.get("https://demoqa.com");
		 
		 //Maximize the window
		 driver.manage().window().maximize();
		 
		 //Click Element text tab 
		 driver.findElement(By.className("card-up")).click();
		 
		//Click Radio button
		 driver.findElement(By.xpath("//span[text()='Radio Button']")).click();
		 
		 //Click Yes radio button
	/*	 WebElement yeradio = driver.findElement(By.xpath("//label[@for='yesRadio']"));
		 
		 JavascriptExecutor jse = (JavascriptExecutor) driver;
		 
		 jse.executeScript("arguments[0].scrollIntoView(true);", yeradio);
		 
		 yeradio.click();
		 
		 String text = driver.findElement(By.xpath("//span[@class='text-success']")).getText();
		 
			System.out.println("Selected checkbox is 'Yes': " + text);  */
		
	
	//Click or verify whether NoRadio button is enabled
		 
		 try {
			 
			 WebElement Norad = driver.findElement(By.xpath("//label[@for='noRadio']"));
			 
			 JavascriptExecutor jse = (JavascriptExecutor) driver;
			 
			 jse.executeScript("arguments[0].scrollIntoView(true);", Norad);
			 
			 //Norad.click();
			
			if (Norad.isEnabled()) {
				
				Norad.click();
				
			} else {
				
				System.out.println("No button is disabled");
			}
			
		} catch (Exception e) {
			
			System.out.println(e.getMessage());
			// TODO: handle exception
		}
	
	
	//Yes Radio button
	driver.findElement(By.xpath("//label[@for='yesRadio']")).click();
	
	String text = driver.findElement(By.xpath("//span[@class='text-success']")).getText();
	 
	System.out.println("Selected checkbox is 'Yes': " + text);
	
	}

}
