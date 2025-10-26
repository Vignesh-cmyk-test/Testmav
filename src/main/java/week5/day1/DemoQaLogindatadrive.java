package week5.day1;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.reporters.jq.Main;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DemoQaLogindatadrive {
	
	static List<String> usernamelist = new ArrayList<String>();
	
	static List<String> passwordlist = new ArrayList<String>();
	
	
	public void readExcel() throws IOException, InvalidFormatException {
			
		File Excel = new File ("C:\\Users\\Vignesh\\eclipse-workspace\\testmav\\Folders\\Loginscenario.xlsx");
		
		XSSFWorkbook wbook = new XSSFWorkbook(Excel);
		
		XSSFSheet sheet = wbook.getSheet("sheet1");
		
		Iterator<Row> iteratorrow = sheet.iterator();
		
		while(iteratorrow.hasNext()) {
			
			Row rowvalue = iteratorrow.next();
			
			
			Iterator<Cell> columnIterator = rowvalue.iterator();
			
			int i =2;
			while(columnIterator.hasNext()) {
				
				if (i%2==0) {
					
					usernamelist.add(columnIterator.next().getStringCellValue());
					
				}else {
					passwordlist.add(columnIterator.next().getStringCellValue()); 
					
				}
				
				i++;
			}
			
			
		}
		

	}
	
	public void login(String uname, String pass) throws InterruptedException {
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
	 
	 WebElement usernam = driver.findElement(By.xpath("//input[@id='userName']"));
	 
	 usernam.sendKeys(uname);
	 
	 //Enter password
	 
	 WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
	 
	 password.sendKeys(pass);
	 
	 //click Login
	 
	 WebElement loginButton = driver.findElement(By.xpath("//button[@id='login']"));
	 
	 JavascriptExecutor loginbutt = (JavascriptExecutor) driver;
	 
	 loginbutt.executeScript("arguments[0].scrollIntoView(true);", loginButton);
	 
	 loginButton.click();
	 
	 Thread.sleep(1500);
	 
	 try {
		 
		 
		 WebElement Logoutbutton = driver.findElement(By.xpath("//button[text()='Log out']"));
		 
		 if (Logoutbutton.isDisplayed()) {
			 
			 System.out.println("Login success");
			
		}else {
			
			System.out.println("Login failed");
		}
		
	} catch (Exception e) {
		// TODO: handle exception
	}
	 
	 driver.quit();
	 
	}
	
	
	
	
	public void executetest() throws InterruptedException {
		
		for (int i = 1; i < usernamelist.size(); i++) {
			
			login(usernamelist.get(i), passwordlist.get(i) );
			
		}
	}
	
	
	
	
	public static void main(String[] args) throws InvalidFormatException, IOException, InterruptedException { 
		
		DemoQaLogindatadrive test = new DemoQaLogindatadrive();
		
		test.readExcel();
		
		
	    // System.out.println("ListUserNames"+ usernamelist );
		
		// System.out.println("PasswordNames"+ passwordlist );
		
		test.executetest();
		
	}
	

}
