package week5.day1;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutomateBrokenlink {

	public static void main(String[] args) throws IOException {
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
		 
         //Scroll to the Link tab
		 
		 WebElement brokentAB = driver.findElement(By.xpath("//span[text()='Broken Links - Images']"));
		 
		 //Scroll using utilClass
		 Utilclass.scrollUpToElement(driver, brokentAB);
		 
//		 JavascriptExecutor jsscroll = (JavascriptExecutor) driver;
//		 
//		 jsscroll.executeScript("arguments[0].scrollIntoView(true);", brokentAB); 
//		 
	 brokentAB.click();
	 
	 //Broken image as webelement
	 
	 WebElement brokeima = driver.findElement(By.xpath("//p[text()='Broken image']"));
	 
	 Utilclass.scrollUpToElement(driver, brokeima);
		 
		 
		 //Validate the broken images
		 
		 List<WebElement> brokenimagecheck = driver.findElements(By.tagName("img"));
		 
		 for (WebElement image : brokenimagecheck) {
			 
			 String Imageurl = image.getAttribute("src");
			 
			 if (Imageurl !=null && !Imageurl.isEmpty() ) {
				 
				 if (isImageBroken(Imageurl)) {
					 System.out.println("Broken Image" + Imageurl);
					
				} else {
					
					System.out.println("Non broken image" + Imageurl );
				}
				
			}
			
		}
		 
		 
		

 }

	 private static boolean isImageBroken(String imageUrl) {
	        try {
	            HttpURLConnection connection = (HttpURLConnection) new URL(imageUrl).openConnection();
	            connection.setRequestMethod("HEAD");
	            connection.setConnectTimeout(5000); // Set timeout
	            connection.setReadTimeout(5000); // Set timeout
	            connection.connect();

	            int responseCode = connection.getResponseCode();
	            // Check if the response code is 404 (Not Found) or any other error code
	            return responseCode >= 400;
	        } catch (IOException e) {
	            // Handle exceptions (e.g., malformed URL, connection issues)
	            return true; // Treat as broken if an exception occurs

	          }
	
      }
    }
