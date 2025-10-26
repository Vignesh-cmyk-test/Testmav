package week1.day1;

import java.util.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demoqa2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		
		ChromeDriver driver = new ChromeDriver();
		
		//driver.manage().wait(2000);
		
		driver.get("https://demoqa.com/");
		
		driver.manage().window().maximize();
		
		driver.get("https://practice.expandtesting.com/dropdown");
		
		WebElement findElement = driver.findElement(By.xpath("//select[@id='dropdown']"));
		
		Select dd = new Select(findElement);
		
		dd.selectByValue("1");
	
 }

}
