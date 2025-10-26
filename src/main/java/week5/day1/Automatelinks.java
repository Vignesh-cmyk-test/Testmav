package week5.day1;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Automatelinks {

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
		 
		 WebElement linktab = driver.findElement(By.xpath("//span[text()='Links']"));
		 
		 JavascriptExecutor jsscroll = (JavascriptExecutor) driver;
		 
		 jsscroll.executeScript("arguments[0].scrollIntoView(true);", linktab); 
		 
		 linktab.click();
		 
		 //Create window handle
		 
		 //Main window handle
		 String mainwindowHandle = driver.getWindowHandle();
		 
		//click the simple link
		 driver.findElement(By.xpath("//a[@id='simpleLink']")).click();

		 //Explicit Wait
		 
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		 
		 wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		 
		 //All window handle
		 Set<String> windowHandles = driver.getWindowHandles();
		 
		 //Iterate all windows
		 for (String handle : windowHandles) {
			 
			 //Pass control to the second window handle
			 if (!handle.equals(mainwindowHandle)) {
				 
				 driver.switchTo().window(handle);
				 
				 break;
	 		
			}
			 
			 String currentUrl = driver.getCurrentUrl();
			 
			 System.out.println(currentUrl);
			 
			 
			 try {
				
			
			//Taking a screenshot 
			 
			 File screenshotFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			 
			 //Destination folder
			 
			 File destinationfolder = new File("C:\\Users\\Vignesh\\eclipse-workspace\\testmav\\Screenshots\\Test.png");
			 
			 //Take screenshot
			 FileUtils.copyFile(screenshotFile, destinationfolder);
			 
			 System.out.println("Screenshot taken" + destinationfolder.getAbsolutePath());
			 
			 }
			 
			 catch (Exception e) {
					// TODO: handle exception
				}
	

			 
	}

}
	
}
