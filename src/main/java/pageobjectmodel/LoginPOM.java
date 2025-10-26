package pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import week5.day1.Baseclass;

public class LoginPOM {
	
/*	//Bookstore tab 
	driver.findelement(By.xpath("//h5[text()='Book Store Application']"));
	
	*/
	
	//Bookstore tab
	@FindBy (xpath = "//h5[text()='Book Store Application']")
	public static WebElement bookstor;
	
	//Login tab
	@FindBy (xpath = "//span[text()='Login']")
	public static WebElement Lgntab;
	
	//Username
	@FindBy (xpath = "//input[@id='userName']")
	public static WebElement usrnam;
	//password
	@FindBy(xpath = "//input[@id='password']")
	public static WebElement paswrd;
		
		
	//Loginbutton
	@FindBy (xpath = "//button[@id='login']" )
	public static WebElement logn;
		
	
  }
