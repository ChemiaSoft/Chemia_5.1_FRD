package com.chemia.formulation.utils;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import com.chemia.formulation.constants.Constants;

public class ExtentReportListeners implements ITestListener {

	public static String Report_OutPut_Path = Constants.Reports_Folder;
	public static String FileName = "Test Execution Report " + Utilitys.Date() + ".html";

	public static ExtentReports EReport;
	public static ExtentReports Report = initReport();
	public static ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();

	public static ExtentReports initReport() {

		Path path = Paths.get(Report_OutPut_Path);
		try {
			if (!Files.exists(path))
				Files.createDirectories(path);
		} catch (Exception e) {
			System.out.println(e);
		}
		ExtentSparkReporter sparkreporter = new ExtentSparkReporter(Report_OutPut_Path + "/" + FileName);
		sparkreporter.config().setDocumentTitle("Chemia FRD Automation Report");
		sparkreporter.config().setReportName("Chemia 5.1 | Formulation Report");
		sparkreporter.config().setTheme(Theme.STANDARD);

		EReport = new ExtentReports();
		EReport.attachReporter(sparkreporter);
		EReport.setSystemInfo("System", "Windows");
		EReport.setSystemInfo("Author", "Narendra");
		EReport.setSystemInfo("Build#", "5.1");
		EReport.setSystemInfo("Team", "TVG");

		return EReport;

	}

//
//	public static void initReport() {
//
//		Path path = Paths.get(Report_OutPut_Path);
//		try {
//			if (!Files.exists(path))
//				Files.createDirectories(path);
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//		sparkreporter = new ExtentSparkReporter(Report_OutPut_Path + FileName);
//		sparkreporter.config().setDocumentTitle("Chemia FRD Automation Report");
//		sparkreporter.config().setReportName("Chemia 5.1 | Formulation Report");
//		sparkreporter.config().setTheme(Theme.DARK);
//
//		EReport = new ExtentReports();
//		EReport.attachReporter(sparkreporter);
//		EReport.setSystemInfo("System", "Windows");
//		EReport.setSystemInfo("Author", "Narendra");
//		EReport.setSystemInfo("Build#", "5.1");
//		EReport.setSystemInfo("Team", "TVG");
//
// }

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Test Suit is started");
		// initReport();
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println(("Test Suite is ending!"));

		EReport.flush();
		try {
			Desktop.getDesktop().browse(new File(Report_OutPut_Path + "/" + FileName).toURI());
		} catch (IOException e) {
			e.printStackTrace();
		}
		/*
		 * When used the thread local to the extent test we need to remove teh test for
		 * that we use this code
		 */
		test.remove();
	}

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest extentTest = EReport.createTest(result.getMethod().getMethodName());
		test.set(extentTest);
		test.get().getModel().setStartTime(getTime(result.getStartMillis()));
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String MethodName = result.getMethod().getMethodName();
		System.out.println("Test " + MethodName + " is Passed");
		test.get().log(Status.PASS, MethodName);
//		test.get().addScreenCaptureFromBase64String(Utilitys.ScreenShortbase64());
		test.get().getModel().setEndTime(getTime(result.getEndMillis()));
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String MethodName = result.getMethod().getMethodName();
		System.out.println("Test " + MethodName + " is Failed");
		test.get().log(Status.FAIL, MethodName);
		test.get().log(Status.FAIL, result.getThrowable());
//		test.get().addScreenCaptureFromBase64String(Utilitys.ScreenShortbase64());
		test.get().getModel().setEndTime(getTime(result.getEndMillis()));

	}

	@Override
	public void onTestSkipped(ITestResult result) {

		String MethodName = result.getMethod().getMethodName();
		System.out.println("Test " + MethodName + " is Skiped");
		test.get().log(Status.SKIP, MethodName);
		test.get().log(Status.SKIP, result.getThrowable());
//		test.get().addScreenCaptureFromBase64String(Utilitys.ScreenShortbase64());
		test.get().getModel().setEndTime(getTime(result.getEndMillis()));

	}

	private Date getTime(long millis) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTimeInMillis(millis);
		return calendar.getTime();
	}

	public static String getTodaysDateTime() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("d-M-yyyy_H:m:s");
		LocalDateTime dateNow = LocalDateTime.now();
		return dateNow.format(date).toString().replaceAll("[-:]", "_");

	}

}
