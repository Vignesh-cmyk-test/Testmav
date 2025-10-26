package week6.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Interaction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Precondition 1 - To call a WebDriver
		 WebDriverManager.chromedriver().setup();
		 
		// WebDriverManager.edgedriver().setup();
		 
		//Precondition 2 - Call a chromedriver 
		 ChromeDriver driver = new ChromeDriver();
		 
		 //open a browser with url
		 driver.get("https://demoqa.com");
		 
		 //Maximize the window
		 driver.manage().window().maximize();
		 
		 //Click Interaction tab 
		 
		 WebElement Interactiontab = driver.findElement(By.xpath("//h5[text()='Interactions']"));
		 
		 JavascriptExecutor jse = (JavascriptExecutor) driver;
		 
		 jse.executeScript("arguments[0].scrollIntoView(true);", Interactiontab);
		 
		 
		 Interactiontab.click();
		 
	/*	 //Click sortable tab 		 
		 WebElement sortable = driver.findElement(By.xpath("//span[text()='Sortable']"));
		 
          JavascriptExecutor sort = (JavascriptExecutor) driver;
		 
		 jse.executeScript("arguments[0].scrollIntoView(true);", sortable);
		 
		 
		 sortable.click();
		 
		 
		 //Store the One as webElement
		 
		 WebElement one = driver.findElement(By.xpath("//div[@class='vertical-list-container mt-4']//div[text()='One']"));
		 
          //Store the three as webElement
		 
		 WebElement three = driver.findElement(By.xpath("//div[@class='vertical-list-container mt-4']//div[text()='Three']"));
		 
		 
		 int y = three.getLocation().getY();
		 
		 int x = three.getLocation().getX();
		 
		 System.out.println(y);
		 
		 Actions act = new Actions (driver);
		 
		 WebElement six = driver.findElement(By.xpath("//div[@class='vertical-list-container mt-4']//div[text()='Six']"));
		 
       JavascriptExecutor sixdrop = (JavascriptExecutor) driver;
		 
       sixdrop.executeScript("arguments[0].scrollIntoView(true);", six);
		 
		 act.clickAndHold(one).clickAndHold(three).release().perform(); */
		 
         WebElement droppable = driver.findElement(By.xpath("//span[text()='Droppable']"));
		 
		 JavascriptExecutor drop = (JavascriptExecutor) driver;
		 
		 drop.executeScript("arguments[0].scrollIntoView(true);", droppable);
		 
		 
		 droppable.click();
		 
		 
		 //Store the drag field as webElement
		 
		 WebElement dragfield = driver.findElement(By.xpath("//div[@id='draggable']"));
		 
		 //Stroe the dropp as webelement
		 
		 WebElement droptarget = driver.findElement(By.xpath("(//div[@id='droppable'])[1]"));
		 
         JavascriptExecutor dragme = (JavascriptExecutor) driver;
		 
         dragme.executeScript("arguments[0].scrollIntoView(true);", dragfield);
         
         //Explicit wait
         
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         
         wait.until(ExpectedConditions.visibilityOfAllElements(dragfield));
		 
		 
	/*	 Point location = dragfield.getLocation();
		 
		 System.out.println("Original location" + location); */
		 
		 Actions builder = new Actions(driver);
		 
		 //builder.dragAndDropBy(dragfield, 300, 60).perform();
		 
		 builder.dragAndDrop(dragfield, droptarget).perform();
		 
		/* Point location2 = dragfield.getLocation();
		 
		 System.out.println("Current location" + location2); */
		 
		
	}

}
