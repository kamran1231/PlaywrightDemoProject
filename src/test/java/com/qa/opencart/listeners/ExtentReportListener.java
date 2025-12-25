package com.qa.opencart.listeners;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.qa.opencart.factory.PlaywrightFactory;

public class ExtentReportListener implements ITestListener {

	private static final String OUTPUT_FOLDER = "./build/";
	private static final String FILE_NAME = "TestExecutionReport.html";

	private static ExtentReports extent = init();
	public static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	private static ExtentReports extentReports;

	
	
	
	private static ExtentReports init() {

		Path path = Paths.get(OUTPUT_FOLDER);

		// if directory exists
		if (!Files.exists(path)) {
			try {

				Files.createDirectories(path);
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}

		}
		
		extentReports = new ExtentReports();
		ExtentSparkReporter reporter = new ExtentSparkReporter(OUTPUT_FOLDER+FILE_NAME);
		reporter.config().setReportName("Open Cart Automation Test Results");
		extentReports.attachReporter(reporter);
		extentReports.setSystemInfo("System", "Window");
		extentReports.setSystemInfo("Author", "kamran AutomationLabs");
		extentReports.setSystemInfo("Build", "1.1");
		extentReports.setSystemInfo("Team", "QMS");
		extentReports.setSystemInfo("Customer Name", "NAL");
		
		return extentReports;

	}
	
	  // ================== SUITE START ==================
    @Override
    public synchronized void onStart(ITestContext context) {
        System.out.println("Test Suite started!");
    }

    // ================== TEST START ==================
    @Override
    public synchronized void onTestStart(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        String qualifiedName = result.getMethod().getQualifiedName();
        int last  = qualifiedName.lastIndexOf(".");
        int mid = qualifiedName.substring(0,last).lastIndexOf(".");
        String className = qualifiedName.substring(mid+1,last);
        
        System.out.println(methodName + " started!");

        ExtentTest extentTest =
                extent.createTest(result.getMethod().getMethodName(), result.getMethod().getDescription());
        
        extentTest.assignCategory(result.getTestContext().getSuite().getName());
        
        extentTest.assignCategory(className);
        test.set(extentTest);
        test.get().getModel().setStartTime(new Date(result.getStartMillis()));
    }

    // ================== TEST PASS ==================
    @Override
    public synchronized void onTestSuccess(ITestResult result) {
    	System.out.println(result.getMethod().getMethodName() + "Passed!");
        test.get().pass("Test Passed");
        test.get().getModel().setEndTime(new Date(result.getEndMillis()));
        
    }

    // ================== TEST FAIL ==================
    @Override
    public synchronized void onTestFailure(ITestResult result) {

    	 test.get().log(Status.FAIL, result.getThrowable());

         try {
             String screenshotPath =
                     PlaywrightFactory.takeScreenshot(result.getMethod().getMethodName());

             test.get().fail("Screenshot on failure",
                     MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

         } catch (IOException e) {
             e.printStackTrace();
         }
    }

    // ================== TEST SKIP ==================
    @Override
    public synchronized void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "Test Skipped");
        test.get().log(Status.SKIP, result.getThrowable());
    }

    // ================== SUITE FINISH ==================
    @Override
    public synchronized void onFinish(ITestContext context) {
        System.out.println("Test Suite is ending!");
        extent.flush();
        test.remove();
    }

}
