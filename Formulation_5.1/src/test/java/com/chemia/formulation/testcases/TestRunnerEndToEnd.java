package com.chemia.formulation.testcases;

import org.testng.TestNG;

import com.chemia.formulation.base.BaseTest;
import com.chemia.formulation.utils.ExtentReportListeners;

public class TestRunnerEndToEnd {

	private static TestNG testNg;

	public static void main(String[] args) {

		ExtentReportListeners ExtentUtils = new ExtentReportListeners();
		testNg = new TestNG();
		testNg.addListener(ExtentUtils);
		testNg.setTestClasses(new Class[] {
				MasterdataTestCases.class,
				ProjectAndProjectTabsTestCases.class,
				ExperimentE2ETestCases.class,
				BaseTest.class });
		testNg.run();

	}

}

