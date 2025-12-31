package com.crm.vcare.Genericlibrary;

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
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class Listenerimplementation extends BaseClass implements ITestListener {
	ExtentReports report;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getName();
		test = report.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getName();
		test.log(Status.PASS, methodName + "passed");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		TakesScreenshot t = (TakesScreenshot) driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/" + name + ".png");
		// TODO Auto-generated method stub
		try {
			Files.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getName();
		test.log(Status.SKIP, methodName + "skipped");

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
		Javautility jutil = new Javautility();
		String dateAndTime = jutil.getDateAndTime("dd-MM-yyyy hh-mm-ss");
		ExtentSparkReporter reporter = new ExtentSparkReporter("./ExtentReports/report.html");
		reporter.config().setDocumentTitle("VCare Report");
		reporter.config().setReportName("Execution Report");
		reporter.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(reporter);

		report.setSystemInfo("url", "http://localhost:8888");
		report.setSystemInfo("os", "windows");
		report.setSystemInfo("browser", "chrome");
		report.setSystemInfo("test engineer", "ashok");
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}

}