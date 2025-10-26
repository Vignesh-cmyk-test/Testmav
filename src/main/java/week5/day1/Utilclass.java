package week5.day1;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Utilclass {
	
	public static void scrollUpToElement(WebDriver driver,WebElement element) {
		
		JavascriptExecutor jase = (JavascriptExecutor)driver;
		
		jase.executeScript("arguments[0].scrollIntoView(true);", element);

	}
	
	public static void ddUsingVistext(WebDriver driver,WebElement element, String vistext) {
		
		Select dropdown = new Select(element);
		
		dropdown.selectByVisibleText(vistext);
		
	}

}
