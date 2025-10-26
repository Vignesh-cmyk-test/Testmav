package week5.day1;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver.Timeouts;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Automatedynamicprops {

	public static void main(String[] args) throws InterruptedException {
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
		 
		 //Implicit wait
		 Timeouts implicitlyWait = driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		 //open a browser with url
		 driver.get("https://demoqa.com");
		 
		 //Maximize the window
		 driver.manage().window().maximize();
		 
		 //Click Element text tab 
		 driver.findElement(By.className("card-up")).click();
		 
		//click dynamic property
		 WebElement dynamicbox = driver.findElement(By.xpath("//span[text()='Dynamic Properties']"));
		 
		 JavascriptExecutor js = (JavascriptExecutor) driver;
		 
		 js.executeScript("arguments[0].scrollIntoView(true);", dynamicbox);
		 
		 dynamicbox.click();
		 
		 //Excplicit wait 
		 
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(7));
		 
		 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Will enable 5 seconds']")));
		 
		 //wait
		// Thread.sleep(6000);
		 
		 driver.findElement(By.xpath("//button[text()='Will enable 5 seconds']")).click();
		 
		 String text = driver.findElement(By.xpath("//button[text()='Visible After 5 Seconds']")).getText();
		 
		 System.out.println(text);
		 
		 /* Wait 
		  * 1. Thread.sleep
		  * 2. Implicit wait
		  * 3. Explicit wait
		  * 
		  * 1. Thread.sleep
		  *  Wait statically upto the provided millisecond
		  *  
		  * 2.  Implicit Wait
		  *  
		  *  User provide the time to interact with the web element/element dynamic 
		  *  
		  *  Wait until the element is visible
		  *  
		  *  Initial providence for implicit wait, applicable for all driver,element,web element, List of web element
		  *  
		  *  
		  *  3. Explicit wait
		  *  
		  *  Logic need to written specific to the element - Selected elements can be applied
		  *  
		  *  
		  *
		  * 
		  */
		 
		 //Color Chnage
		 
		 try {
			
		
		 
		 WebElement button = driver.findElement(By.xpath("//button[@id='colorChange']"));
		 
		 String Initialcolor = button.getCssValue("color");
		 
		 System.out.println("Inital button color" + Initialcolor);
		 
		 
		 try {
			 
			 Thread.sleep(5500);
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		 
		 String Finalcolor = button.getCssValue("color");
		 
		 
		 System.out.println("Final button color" + Finalcolor );
		 
	}
		 
		 catch (Exception e) {
				// TODO: handle exception
			}
		 
			 
	}

}
