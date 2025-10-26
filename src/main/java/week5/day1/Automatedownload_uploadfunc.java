package week5.day1;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Automatedownload_uploadfunc {

	private static String filepath;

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
		 
         //Download module 
		 driver.findElement(By.xpath("//span[text()='Downloads']")).click();
		 
		 //Click & download 
		 driver.findElement(By.xpath("//span[text()='Documentation']")).click();
		 
		 //Verify whether download is done
		 
		
		File downloadfile = new File (filepath + "C:\\Users\\Vignesh\\Downloads\\Test.jpeg"); 
		
		if (downloadfile.exists()) {
			
			System.out.println("File is downloaded properly");
			
		} else {
			System.out.println("Download not success");
		}
		
		//Upload button
		
		WebElement uploadfunction = driver.findElement(By.xpath("//span[text()='Projects']"));
		
		//Define the file path
		
		String filepath = "C:\\Users\\\\Vignesh\\\\Downloads\\\\Test.jpeg";
		
		//Send the file to upload folder
		
		uploadfunction.sendKeys(filepath);
		
		//Click & upload the file 
		
		WebElement submit = driver.findElement(By.xpath("submitButton"));
		
		submit.click();
		
		//Alerts 
		
		WebElement element = driver.findElement(By.xpath("//button[text()='Alert']"));
		
		Alert alert = driver.switchTo().alert();
		
		alert.sendKeys("Testalert");
		
		
		/* 1. Date picker
		 * 2. Tool tip
		 * 3. Hover the mouse wait & click
		 * 4. Sortable 
		 * 5. Droppable
		 * 
		 * 
		 * 
		 */
		
		 
		 
	
      }
    }
