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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Automate_Mouse_others {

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
		 
         //Click the widgets
		 WebElement widgets = driver.findElement(By.xpath("(//span[@class='pr-1'])[4]"));
		 
		 
		 JavascriptExecutor jse = (JavascriptExecutor)driver;
		 
		 jse.executeScript("arguments[0].scrollIntoView(true);", widgets);
		 
		 widgets.click();
		 
		 //click the tooltip tab
		 WebElement tooltiptab = driver.findElement(By.xpath("//span[text()='Tool Tips']"));
		 
		 tooltiptab.click();
		 
		 //Tooltip button
		 
		 WebElement tooltipbutton = driver.findElement(By.xpath("//button[@id='toolTipButton']"));
		 
		 //Place javascriptexeutor
		 
		 //Perform mouse operation
		 
		 Actions action = new Actions(driver);
		 
		 action.moveToElement(tooltipbutton).perform();
		
		//Validate the title of the tooltip
		String tooltip = tooltipbutton.getAttribute("title");
		
		//Print
		System.out.println(tooltip);
	
      }
    }
