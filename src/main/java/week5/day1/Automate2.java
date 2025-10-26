package week5.day1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Automate2 {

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
		 
		 //open a browser with url
		 driver.get("https://erail.in/");
		 
		 //Maximize the window
		 driver.manage().window().maximize();
		 
		 driver.findElement(By.xpath("//input[@value='Get Trains']")).click();
		 
		 Thread.sleep(1000);
		 
		 List<WebElement> elements = driver.findElements(By.xpath("//div[@id='divTrainsList']//table//tbody//tr"));
		
		 int size = elements.size();
		 
		 System.out.println(size);
		 
		 driver.findElement(By.xpath("//table//tbody//tr//a[@title='Click on train number to View fare and schedule']"));
		 
		 
	}

}
