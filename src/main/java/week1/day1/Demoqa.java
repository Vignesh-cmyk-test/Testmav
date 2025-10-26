package week1.day1;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demoqa {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		
		ChromeDriver driver = new ChromeDriver();
		
		// Wait for the button to be clickable
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://demoqa.com/");
		
	driver.manage().window().maximize();
		
	driver.findElement(By.xpath("(//div[@class='card-up'])[1]")).click();
		
		driver.findElement(By.xpath("(//li[@id='item-0'])[1]")).click();

		driver.findElement(By.xpath("//input[@class=' mr-sm-2 form-control']")).sendKeys("Test");
		
		driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("vigneshsanthanam482@gmail.com");
		
		driver.findElement(By.xpath("//textarea[@id='currentAddress']")).sendKeys("Chennai");
		
		driver.findElement(By.xpath("//textarea[@id='permanentAddress']")).sendKeys("coimbatore");
		
		//Get Header text
		String text2 = driver.findElement(By.xpath("//h1[text()='Text Box']")).getText();
		
		if(text2.equalsIgnoreCase("Text Box")) {
			System.out.println("Header is correct");
		}else {
			System.out.println("Wrong page");
		} 
		
		//Scroll until the element
		
		WebElement button = driver.findElement(By.id("submit"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].scrollIntoView(true);", button);
		
		button.click();
		
		//Get the text outputs
		
		List<WebElement> findElements = driver.findElements(By.xpath("//div[@id = 'output']//div//p"));
		
		for (WebElement webElement : findElements) {
			
			String text = webElement.getText();
			
			System.out.println(text);
			
		}
		
		
		
        WebElement checkbutton = driver.findElement(By.xpath("//span[text()='Check Box']"));
		
		JavascriptExecutor jscheck = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].scrollIntoView(true);", checkbutton);
		
		checkbutton.click();
		
		//Click the radio button
		
		driver.findElement(By.xpath("//button[@aria-label='Expand all']")).click();
				
		driver.findElement(By.xpath("//span[text()='Notes']")).click();
		
		driver.findElement(By.xpath("//span[text()='Commands']")).click();
		
		//print all the selected 
		 
		List<WebElement> findElements2 = driver.findElements(By.xpath("//div[@id='result']//span"));

        // Remove the element at index 1 before iteration to avoid modifying the list while iterating
        if (findElements2.size() > 1) {
            findElements2.remove(0);
        }

        // Iterate over the remaining elements
        for (WebElement webElement : findElements2) {
            String text = webElement.getText();
            System.out.println(text);
  
        }
        
        //Click the radio button 
        
        driver.findElement(By.xpath("//span[text()='Radio Button']")).click();
        
        //Validate the disabled button
        try {
            // Locate the "No" radio button and check if it's enabled
            WebElement noRadioButton = driver.findElement(By.xpath("//input[@id='noRadio']"));
            
            // Check if the button is enabled before clicking
            if (noRadioButton.isEnabled()) {
                noRadioButton.click(); // Click the button if it's enabled
            } else {
                // Button is disabled, handle accordingly
                System.out.println("button 'No' is disabled");
               
            }
        } catch (Exception e) {
            // If there was an issue finding the element or clicking
            System.out.println("Error: " + e.getMessage());
        }
        

     // Click impressive button
        try {
            
            // Locate the label element
            WebElement label = driver.findElement(By.xpath("//label[@for='impressiveRadio']"));
 
            // Click the label
            label.click();
            
            WebElement findElement = driver.findElement(By.xpath("//p//span[@class='text-success']"));
            
            System.out.println("Selected check box is:" + findElement.getText());
            
        } catch (Exception e) {
        	
            System.out.println("Error: " + e.getMessage());
        }
        
        //Click the web table
        
        driver.findElement(By.xpath("//span[text()='Web Tables']")).click();
        
        //Set the row size to 5
        
        WebElement findElement = driver.findElement(By.xpath("//select[@aria-label='rows per page']"));
        
        Select dd = new Select(findElement); 
        
        dd.selectByIndex(0);
        
        //Get the row size
        
        List<WebElement> findElements3 = driver.findElements(By.xpath("//div[@class='rt-tbody']//div[@class='rt-tr-group']"));
        
        int size = findElements3.size();
        
        System.out.println("Table row count should be 5= " + size);
        
        
     // Get the current window handle (main window)
        String mainWindowHandle = driver.getWindowHandle();
        
        //click Add button
        driver.findElement(By.xpath("//button[@id='addNewRecordButton']")).click();

        // Get all window handles
        Set<String> windowHandles = driver.getWindowHandles();

        // Switch to the new window
        for (String handle : windowHandles) {
            if (!handle.equals(mainWindowHandle)) {
                driver.switchTo().window(handle);
                break; // Switch to the new window and exit the loop
            }
        }
        
        //Enter info to create a new row in the web table
        driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Test name");
        
        driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Test name");
        
        driver.findElement(By.xpath("//input[@placeholder='name@example.com']")).sendKeys("vigneshsanthanam482@gmail.com");
        
        driver.findElement(By.xpath("//input[@placeholder='Age']")).sendKeys("30");
        
        driver.findElement(By.xpath("//input[@placeholder='Salary']")).sendKeys("3000");
        
        driver.findElement(By.xpath("//input[@placeholder='Department']")).sendKeys("QA");
        
        driver.findElement(By.xpath("//button[@id='submit']")).click();
        
        //Check the empty rows in the table
        
        //Get table 
        WebElement table = driver.findElement(By.xpath("//div[@class='rt-table']"));
        
        List<WebElement> tablerow = driver.findElements(By.xpath("//div[@class='rt-tbody']//div[@class='rt-tr-group']"));
        
        int rowcount = 0;
        
        for (WebElement rows : tablerow) {
        	
        	List<WebElement> celldata = rows.findElements(By.xpath("//div[@class='rt-tr-group']//div"));
        	
        	boolean isemptyRow =true;
        	
        	for (WebElement clldat : celldata) {
        		
        		String trim = clldat.getText().trim();
        		
        		if (!trim.isEmpty()) {
        			  			
        			isemptyRow = false;
        			
        			break;
					
				}
			}
        	
        	 // If the row is not empty (it contains data), increment the count
            if (!isemptyRow) {
            	rowcount++;
            	
            }
        }
        // Output the number of rows with data
       System.out.println("Rows with data including header: " + rowcount);

        
     //Click button tab
        driver.findElement(By.xpath("//span[text()='Buttons']")).click();
        
      //input[@placeholder='Last Name']
        
        String text = driver.findElement(By.xpath("//h1[text()='Buttons']")).getText();
        
        if (text.equals("Buttons")) {
        	System.out.println("Landed in buttons tab");
			
		}else {
			System.out.println("Not the right tab");
		}
        
        //Double click the button
        
        WebElement doubcl = driver.findElement(By.xpath("//span[text()='Buttons']"));
        
        Actions act = new Actions(driver);
        
        act.doubleClick(doubcl).perform();
        
       // Thread.sleep(1000);
        
   /*    //check whether double click is performed 
        
        WebElement doubchekc = driver.findElement(By.xpath("//p[@id='doubleClickMessage']"));
        
        if (doubchekc.isDisplayed()) {
        	
        	System.out.println("Double click works");		
		} else {
			System.out.println("double click not works");
		} 

        
        //Click links button 
        
        driver.findElement(By.xpath("//span[text()='Links']")).click();
        
        //click the link
        
        WebElement link = driver.findElement(By.xpath("//a[@id='simpleLink']"));
        
        link.click();
        
        //Wait
        
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        
     // Get the window handles (IDs) of all open tabs
        Set<String> windowHandles1 = driver.getWindowHandles();
        Iterator<String> iterator = windowHandles1.iterator();

        // Switch to the new tab (the second tab)
        String parentTab = iterator.next(); // Parent tab
        String childTab = iterator.next();  // New tab

        // Switch to the new tab
        driver.switchTo().window(childTab);
        
     // Verify the title or URL of the new tab (optional)
        System.out.println("New Tab Title: " + driver.getTitle());
        System.out.println("New Tab URL: " + driver.getCurrentUrl());

        // Perform further interactions in the new tab (optional)
        // Example: Verify an element in the new tab
        WebElement elementInNewTab = driver.findElement(By.xpath("//div[@class='home-banner']"));  // Adjust the locator
        System.out.println("Element Text in New Tab: " + driver.getSessionId());

        // Switch back to the parent tab
        driver.switchTo().window(parentTab);

        // Perform actions on the parent tab (optional)
        System.out.println("Parent Tab Title: " + driver.getTitle());  */
        
        //Broken links
        
        WebElement links = driver.findElement(By.xpath("//span[text()='Broken Links - Images']"));
		
		JavascriptExecutor check = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].scrollIntoView(true);", links);
		
		links.click();
        
        try {
           
            // Find all <img> elements on the page
            List<WebElement> images = driver.findElements(By.tagName("img"));

            // Loop through the images and check if any are broken and clickable
            for (WebElement image : images) {
                // Get the 'src' attribute of the image
                String imageSrc = image.getAttribute("src");

                // Check if the image is broken (by 'src' being empty or pointing to a missing file)
                if (imageSrc == null || imageSrc.isEmpty() || !isImageLoaded(image)) {
                    System.out.println("Broken image found: " + imageSrc);

                    // Validate if the broken image is clickable
                    if (isClickable(image)) {
                        System.out.println("Broken image is clickable.");
                        image.click(); // Attempt to click on the broken image if it's clickable
                    } else {
                        System.out.println("Broken image is not clickable.");
                    }
                    break; // Exit after processing the first broken image
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
	}


	
	 private static boolean isClickable(WebElement image) {
		// TODO Auto-generated method stub
		return false;
	}

	private static boolean isImageLoaded(WebElement image) {
		// TODO Auto-generated method stub
		return false;
	}


	
}


	
		
		
        
        
        

      

        
        
    
    
	
 


