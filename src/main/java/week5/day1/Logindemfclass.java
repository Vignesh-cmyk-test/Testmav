package week5.day1;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import pageobjectmodel.LoginPOM;

public class Logindemfclass extends Baseclass{
	
	
	//LoginPOM pomn = new LoginPOM();
	
	@Test
	public void logtest() {
		
		PageFactory.initElements(driver, LoginPOM.class);
		
		LoginPOM.bookstor.click();
		
		LoginPOM.Lgntab.click();
		
		LoginPOM.usrnam.sendKeys("Vignesh");
		
		LoginPOM.paswrd.sendKeys("password");
		
		LoginPOM.logn.click();
		
		
		
		
	}
	
	


}
