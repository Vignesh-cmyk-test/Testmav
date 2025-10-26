package retry;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.Status;
import week5.day1.Baseclass;

public class TestListener extends Baseclass implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
//        // Safe to log now
//        startTest(result.getMethod().getMethodName());
//        logInfo("Test Started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logPass("Test Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logFail("Test Failed: " + result.getMethod().getMethodName());
        logFail("Reason: " + result.getThrowable().getMessage());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logInfo("Test Skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onStart(ITestContext context) {
        // ❌ DO NOT log with ExtentTest here
        System.out.println(">> Suite started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println(">> Suite finished: " + context.getName());
    }
}
