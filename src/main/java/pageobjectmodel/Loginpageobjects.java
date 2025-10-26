package pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;

public class Loginpageobjects  {
	
	//Bookstore tab 
	@FindBy(xpath = "//h5[text()='Book Store Application']")
	public static WebElement bookstore;
	
	//Login tab
	@FindBy(xpath= "//span[text()='Login']")
	public static WebElement logintab;
	
	//username
	@FindBy (xpath = "//input[@id='userName']" )
	public static WebElement usernam;
	
	//password
	@FindBy(xpath = "//input[@id='password']")
	public static WebElement passwor;
	
	//Loginbutton
	@FindBy (xpath = "//button[@id='login']" )
	public static WebElement loginbutton;
	
	
	
	
	
	/*
	//Bookstore tab 
	
	public static WebElement bookStoreTab(WebDriver driver) {
		
		return driver.findElement(By.xpath("//h5[text()='Book Store Application']"));
	}
	
	//Login tab
	
   public static WebElement loginTab(WebDriver driver) {
		
	   return driver.findElement(By.xpath("//span[text()='Login']"));
	}
   
     //User name
	
       public static WebElement userName(WebDriver driver) {
		
    	  return driver.findElement(By.xpath("//input[@id='userName']"));
	}
       
     //Password
   	
       public static WebElement passWord(WebDriver driver) {
    		
    	  return driver.findElement(By.xpath("//input[@id='password']"));
    	}
       
     //Password
      	
       public static WebElement loginButton(WebDriver driver) {
    		
    	  return  driver.findElement(By.xpath("//button[@id='login']"));
    	}
   
  */
}
