package week1.day1;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demoqa3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		
		ChromeDriver driver = new ChromeDriver();
		
		// Wait for the button to be clickable
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://demoqa.com/");
		
	driver.manage().window().maximize();
	
	//Click Elements
	driver.findElement(By.xpath("(//div[@class='card-up'])[1]")).click();
	
/*	//Click Links
	WebElement Lik = driver.findElement(By.xpath("//span[text()='Broken Links - Images']"));
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	js.executeScript("arguments[0].scrollIntoView(true);", Lik);
		
	//Click Links
	driver.findElement(By.xpath("//span[text()='Broken Links - Images']")).click();
	
	Lik.click();
	
	try {
        
        // Find the button by its locator (e.g., using id, name, or XPath)
        WebElement broken = driver.findElement(By.xpath("//a[text()='Click Here for Broken Link']"));

        // Click the button
        broken.click();

        // Wait for the page or element to load after the click (optional but useful for dynamic content)
        Thread.sleep(2000);  // Wait for 2 seconds (replace with explicit wait if needed)

     // Take a screenshot
        File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Specify the destination file for the screenshot
        File destinationFile = new File("C:\\Users\\Vignesh\\OneDrive\\Desktop\\New folder\\Test.png");

       
            // Copy the screenshot file to the destination file
            FileUtils.copyFile(screenshotFile, destinationFile);
            System.out.println("Screenshot saved to: " + destinationFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }  */
	
/*	//File upload 
	
	driver.findElement(By.xpath("//span[text()='Upload and Download']")).click();
	
	WebElement upload = driver.findElement(By.xpath("//input[@id='uploadFile']"));
	
	String filepath = "C:\\Users\\Vignesh\\OneDrive\\Desktop\\New folder\\Test.png";
	
	upload.sendKeys(filepath);
	
	Thread.sleep(1500);
	
	WebElement uploadpath = driver.findElement(By.xpath("//p[@id='uploadedFilePath']"));
	
	String text = uploadpath.getText();
	
	if (text.equals("C:\\fakepath\\Test.png")) {
		
		System.out.println("Doc upload success");
		
	}else {
		System.out.println("Doc upload failed");
	}
	
	try {
		
		//Download check
		
		// Find the download link/button
	    driver.findElement(By.xpath("//a[@id='downloadButton']")).click();

	    Thread.sleep(2000);

	    // Verify if the file exists in the download folder
	    File downloadedFile = new File(filepath + "C:\\Users\\Vignesh\\Downloads\\sampleFile.jpeg");  // Replace with the downloaded file's name
	    if (downloadedFile.exists()) {
	        System.out.println("File downloaded successfully!");
	    } else {
	        System.out.println("File not found in the download directory.");
	    }
		
	} 
	
    
    catch (Exception e) {
		System.out.println(e.getMessage());
	} */
	
	//Click widgets
	
	//Click Links
		WebElement wid = driver.findElement(By.xpath("//div[@id='app']/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[4]/span[1]/div[1]"));
		
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		
		js1.executeScript("arguments[0].scrollIntoView(true);", wid);
		
		wid.click();
	
		//Click Date picker
	driver.findElement(By.xpath("//span[text()='Date Picker']")).click();
	
	//Click Select date
	driver.findElement(By.xpath("//input[@id='datePickerMonthYearInput']")).click();
	
	//Click the year drop down
	
	WebElement yeardrop = driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']"));
	
	Select dd = new Select(yeardrop);
	
	dd.selectByVisibleText("1996");
	
	driver.findElement(By.xpath("//div[@class='react-datepicker__month']//div[@class='react-datepicker__day react-datepicker__day--010']")).click();
	
	//Click slider
	driver.findElement(By.xpath("//span[text()='Slider']")).click();
	
	
	
	
	}
}
	




	
		
		
        

        

      

        
        
    
    
	
 


