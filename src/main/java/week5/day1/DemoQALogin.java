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
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjectmodel.Loginpageobjects;

public class DemoQALogin extends Baseclass{
	
	@Test

	public void DemoQa () throws IOException {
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
		
	/*	//Precondition 1 - To call a WebDriver
		 WebDriverManager.chromedriver().setup();
		 
		// WebDriverManager.edgedriver().setup();
		 
		//Precondition 2 - Call a chromedriver 
		 ChromeDriver driver = new ChromeDriver();
		 
		 //open a browser with url
		 driver.get("https://demoqa.com");
		 
		 //Maximize the window
		 driver.manage().window().maximize();  */
		 
		 
		 //Using @FindBy
		 
		 PageFactory.initElements(driver, Loginpageobjects.class);
		 
		 Loginpageobjects.bookstore.click();
		 
		 Loginpageobjects.logintab.click();
		 
		 Loginpageobjects.usernam.sendKeys("Vigneshtest#78");
		 
		 Loginpageobjects.passwor.sendKeys("Passcode!#78");
		 
		 Loginpageobjects.loginbutton.click();
		 
		 
		 
		 
	/*	 //Create an object for Pageobject
		 
		// Loginpageobjects loginpage = new Loginpageobjects();
		 
		 Loginpageobjects.bookStoreTab(driver).click();
		 
		 Loginpageobjects.loginTab(driver).click();
		 
		 Loginpageobjects.userName(driver).sendKeys("Vigneshtest#78");
		 
		 Loginpageobjects.passWord(driver).sendKeys("Passcode!#78");
		 
		 Loginpageobjects.loginButton(driver).click(); */
		 
		 
		 
		 
		 
		 
	/*	 //Click Element text tab 
		 WebElement Bookstore = driver.findElement(By.xpath("//h5[text()='Book Store Application']"));
		 
		 JavascriptExecutor jsscroll = (JavascriptExecutor) driver;
		 
		 jsscroll.executeScript("arguments[0].scrollIntoView(true);", Bookstore); 
		 
		 Bookstore.click();
		 
		 //Click Login 
		 
		 WebElement Loginbutton = driver.findElement(By.xpath("//span[text()='Login']"));
		 
		 JavascriptExecutor jslogin = (JavascriptExecutor) driver;
		 
		 jslogin.executeScript("arguments[0].scrollIntoView(true);", Loginbutton);
		 
		 Loginbutton.click();
		 
		 //Click user name 
		 
		 driver.findElement(By.xpath("//input[@id='userName']")).sendKeys("Vigneshtest#78");
		 
		 //Enter password
		 
		 driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Passcode!#78");
		 
		 //click Login
		 
		 WebElement loginButton = driver.findElement(By.xpath("//button[@id='login']"));
		 
		 JavascriptExecutor loginbutt = (JavascriptExecutor) driver;
		 
		 loginbutt.executeScript("arguments[0].scrollIntoView(true);", loginButton);
		 
		 loginButton.click();		 */
		
}
	
}
