package week5.day1;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BaseclassTest {
  @Test
  public void Test () {
	  
	  System.out.println("Im@Test");
  }
  
  @BeforeMethod
  public void beforeMethod() {
	  
	  System.out.println("I'm @BeforeMethod");
  }
  

  @AfterMethod
  public void afterMethod() {
	  
	  System.out.println("I'm @AfterMethod");
  }

  @BeforeClass
  public void beforeClass() {
	  
	  System.out.println("I'm @beforeclass");
  }

  @AfterClass
  public void afterClass() {
	  
	  System.out.println("I'm @Afterclass");
  }

  @BeforeTest
  public void beforeTest() {
	  
	  System.out.println("I'm @beforetest");
  }

  @AfterTest
  public void afterTest() {
	  
	  System.out.println("I'm @Aftertest");
  }

  @BeforeSuite
  public void beforeSuite() {
	  
	  System.out.println("I'm @beforesuite");
  }

  @AfterSuite
  public void afterSuite() {
	  
	  System.out.println("I'm @Aftersuite");
  }
  
  /*Groups 
   *  1. Smoke 
   *  2. Sanity 
   *  3. Regression
   * 
   * 
   * 
   * 
   * 
   */

}
