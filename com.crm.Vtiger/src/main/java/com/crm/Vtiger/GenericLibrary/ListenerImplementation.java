package com.crm.Vtiger.GenericLibrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplementation  extends Baseclass implements ITestListener{
ExtentReports report;
ExtentTest test;


	@Override
	public void onTestStart(ITestResult result) {
		String methodname = result.getName();
	  test= report.createTest(methodname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
	String methodname = result.getName();
	test.log(Status.PASS, methodname+ " -->Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodname = result.getName();
		TakesScreenshot t=(TakesScreenshot) driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		JavaUtility j=new JavaUtility();
		String dateAndTime = j.getCalenderDetails();
		File dest = new File("./Screenshot/"+methodname +dateAndTime+".jpeg");
		try {
			Files.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		test.log(Status.FAIL, methodname+ " -->failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
	ExtentSparkReporter reporter=new ExtentSparkReporter("./ExtentReports/Report.html");
	reporter.config().setDocumentTitle("VtigerProject");
	reporter.config().setReportName("Vtiger ExecutionReport");
	reporter.config().setTheme(Theme.STANDARD);
	
	report=new ExtentReports();
	report.attachReporter(reporter);
	report.setSystemInfo("Base url", "https://localhost:8888");
	report.setSystemInfo("OS", "Windows");
	report.setSystemInfo("Browser", "chrome");
	report.setSystemInfo("Test Engineer", "Nade Ali");
	
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}

}
