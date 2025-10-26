package week2.day1;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Performance {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
        WebDriverManager.chromedriver().setup();
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/");
		
	driver.manage().window().maximize();
	
	//Implicit wait
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	//Explicit wait
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	//Click Element tab & print
		String text = driver.findElement(By.xpath("(//div[@class='card-up'])[1]")).getText();
		
		System.out.println(text);
	
	//Click Element tab 
	driver.findElement(By.xpath("(//div[@class='card-up'])[1]")).click();
	
	//Click widget
	driver.findElement(By.xpath("//div[text()='Widgets']")).click();	
		
	
		
	}
	

}
