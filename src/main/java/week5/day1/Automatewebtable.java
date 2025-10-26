package week5.day1;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Automatewebtable {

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
		 
		//Click web table
		 driver.findElement(By.xpath("//span[text()='Web Tables']")).click();
		 
		 //click dropdpwn button
		 WebElement pagedrop = driver.findElement(By.xpath("//select[@aria-label='rows per page']"));
		 
		 //Select Using UtilClass
		 
		 Utilclass.ddUsingVistext(driver, pagedrop, "20 rows");
		 
//		 //Drop down
//		 Select drop = new Select(pagedrop);
//		 
//		 drop.selectByValue("5");
		 
		 //Check whether 5 rows are available
		List<WebElement> elements = driver.findElements(By.xpath("//div[@class='rt-tbody']//div[@class='rt-tr-group']"));
		 
		int size = elements.size();
		 
		 System.out.println("Should be 5=:" + size);
		 
		 
		 List<WebElement> elements2 = driver.findElements(By.xpath("(//div[@class='rt-tr-group'])[2]//div//div"));
		 
		 for (WebElement webElement : elements2) {
			 
			 String text = webElement.getText();
			 
			 System.out.println(text);
			 
		 }

				//Validate the correct data of text is print	
			 
			 String expectedname = "Alden";
			 
			 if (!elements2.isEmpty()) {
				 
				 String firstname = elements2.get(0).getText();
				 
				 if (firstname.equals(expectedname)) {
					 
					 System.out.println("Row data is corectly printed");
					
				}else {
					
					System.out.println("Text mismatched");
				}
		
			 }
			 
			 //Handling multiple windows
			 
			 //Click Add button 
			 driver.findElement(By.xpath("//button[@id='addNewRecordButton']")).click();
			 
			 //Store the multiple windows as a variable
			 Set<String> windowHandles = driver.getWindowHandles();
			 
		/*	 for (String handle : windowHandles) {
				
			}  */
			 
			 Iterator<String> iterator = windowHandles.iterator();
			 
			 //Store the windows seperately in string data type
			 
			 //Parentwindow
			// String Parentwindow = iterator.next();
			 
			 //Childwindow
			// String Childwindow = iterator.next();
			 
			 //Pass the control to desired window
			// driver.switchTo().window(Childwindow);
			 
			 driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Ravi");
			 
			 driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("Kumar");
			 
			 driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("Vignesh.santhanam@482gmail.com");
			 
			 driver.findElement(By.xpath("//input[@id='age']")).sendKeys("27");
			 
			 driver.findElement(By.xpath("//input[@id='salary']")).sendKeys("40");
			 
			 driver.findElement(By.xpath("//input[@id='department']")).sendKeys("Mech$");
			 
			 driver.findElement(By.xpath("//button[@id='submit']")).click();
			 
			// driver.switchTo().window(Parentwindow);
			 
	}

}
