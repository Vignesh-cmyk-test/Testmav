package week6.day1;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Logintest {
	
	static ChromeDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Precondition 1 - To call a WebDriver
		 WebDriverManager.chromedriver().setup();
		 
		// WebDriverManager.edgedriver().setup();
		 
		//Precondition 2 - Call a chromedriver 
		 driver = new ChromeDriver();
		 
		 //open a browser with url
		 driver.get("Url");
		 
		 //Maximize the window
		 driver.manage().window().maximize();
		 
		 

	}

}
