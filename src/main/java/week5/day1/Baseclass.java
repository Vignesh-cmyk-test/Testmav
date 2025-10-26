package week5.day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.lang.reflect.Method;

import org.openqa.selenium.By;
import org.testng.annotations.*;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {

    public static WebDriver driver;
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> parentTest = new ThreadLocal<>();
    private static ThreadLocal<ExtentTest> childTest = new ThreadLocal<>();

    @BeforeSuite
    public void setupSuite() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        ExtentSparkReporter spark = new ExtentSparkReporter("./test-output/TestsReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Tester", "Vignesh");
        extent.setSystemInfo("Environment", "QA");
    }

    @BeforeMethod
    public void setupTest(Method method) {
        driver.get("https://demoqa.com/");
        driver.manage().window().maximize();
        driver.findElement(By.className("card-up")).click();

        // Create parent test for the class (module) if not already created
        String className = method.getDeclaringClass().getSimpleName();
        ExtentTest parent = extent.createTest(className);
        parentTest.set(parent);

        // Create child test for the method
        ExtentTest child = parent.createNode(method.getName());
        childTest.set(child);
    }

    @AfterSuite
    public void teardownSuite() {
        if (driver != null) driver.quit();
        extent.flush();
    }

    public void logInfo(String message) {
        if (childTest.get() != null) childTest.get().info(message);
    }

    public void logPass(String message) {
        if (childTest.get() != null) childTest.get().pass(message);
    }

    public void logFail(String message) {
        if (childTest.get() != null) childTest.get().fail(message);
    }
}
