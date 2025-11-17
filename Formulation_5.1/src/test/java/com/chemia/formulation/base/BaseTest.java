package com.chemia.formulation.base;

import java.awt.AWTException;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.chemia.formulation.constants.Constants;
import com.chemia.formulation.driverfactory.DriverFactory;
import com.chemia.formulation.pages.AddProjectPage;
import com.chemia.formulation.pages.CompaneyPage;
import com.chemia.formulation.pages.DosagFormPage;
import com.chemia.formulation.pages.EmbaddedExcelPage;
import com.chemia.formulation.pages.ExperimenEditorPage;
import com.chemia.formulation.pages.InnovatorParametersPage;
import com.chemia.formulation.pages.LandingDashboardPage;
import com.chemia.formulation.pages.LeftMenu;
import com.chemia.formulation.pages.LoginPage;
import com.chemia.formulation.pages.Mainpage;
import com.chemia.formulation.pages.ManfacturingMethodsPage;
import com.chemia.formulation.pages.ManfacturingStepsPage;
import com.chemia.formulation.pages.NoteBookPages;
import com.chemia.formulation.pages.ObservationParametersPage;
import com.chemia.formulation.pages.ProjectPage;
import com.chemia.formulation.pages.QaSettingsPage;
import com.chemia.formulation.pages.SuccessMessagePage;
import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.ExcelUtilitys;
import com.chemia.formulation.utils.ExtentReportListeners;
import com.chemia.formulation.utils.Utilitys;

public class BaseTest {
	public WebDriver driver;
	public Constants cons;
	public Utilitys utils;
	public ElementalUtilis Eutil;
	public Mainpage mainpage;
	public LeftMenu leftmenu;
	public LoginPage loginpage;
	public ExcelUtilitys ExcelUtils;
	public CompaneyPage companeyPage;
	public DriverFactory driverfactory;
	public DosagFormPage dosageformpage;
	public EmbaddedExcelPage embadedexcelpage;
	public ExtentReportListeners Extentreport;
	public LandingDashboardPage landingdashboardpage;
	public ManfacturingStepsPage manfacturingstepspage;
	public InnovatorParametersPage innovatorparameterpage;
	public ManfacturingMethodsPage manfacturingmethodspage;
	public ObservationParametersPage observationparameterpage;
	public AddProjectPage addprojectpage;
	public ProjectPage projectpage;
	public NoteBookPages notebook;
	public QaSettingsPage qasettingspage;
	public ExperimenEditorPage experimenteditorpage;
	public SuccessMessagePage successmessagepage;

	@BeforeClass
	public void DriverSetp() {
		driverfactory = new DriverFactory();
		driver = driverfactory.GetBrowser();
		cons = new Constants();
		utils = new Utilitys(driver);
		Eutil = new ElementalUtilis(driver);
		mainpage = new Mainpage(driver);
		mainpage = new Mainpage(driver);
		leftmenu = new LeftMenu(driver);
		loginpage = new LoginPage(driver);
		ExcelUtils = new ExcelUtilitys();
		companeyPage = new CompaneyPage(driver);
		dosageformpage = new DosagFormPage(driver);
		Extentreport = new ExtentReportListeners();
		embadedexcelpage = new EmbaddedExcelPage(driver);
		landingdashboardpage = new LandingDashboardPage(driver);
		manfacturingstepspage = new ManfacturingStepsPage(driver);
		innovatorparameterpage = new InnovatorParametersPage(driver);
		manfacturingmethodspage = new ManfacturingMethodsPage(driver);
		observationparameterpage = new ObservationParametersPage(driver);
		addprojectpage = new AddProjectPage(driver);
		projectpage = new ProjectPage(driver);
		notebook = new NoteBookPages(driver);
		qasettingspage = new QaSettingsPage(driver);
		experimenteditorpage = new ExperimenEditorPage(driver);
		successmessagepage = new SuccessMessagePage(driver);

	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}

	public void EnterCompaneyShortName() {

		try {
			boolean result = companeyPage.IsCompaneyLogoIsDisplayed();
			if (!result) {
				System.out.println("Companey Short Name Page is not displayed");
			}
			companeyPage.setCompanyName("cpl");
			companeyPage.ClickNextButton();

		} catch (Exception e) {
			System.out.println(e);

		}

	}

	public void TriggerLogin(String Role) throws Exception {

		try {
			driver.get(utils.prop.getProperty("url"));

//			boolean Companey = companeyPage.IsCompaneyLogoIsDisplayed();
//			if (Companey)
//				try {
//					EnterCompaneyShortName();
//				} catch (Exception e) {
//					System.out.println("Application is opened at loogin page");
//
//				}
			String username = Role;
			String Password = utils.prop.getProperty("password");
			loginpage.WaitForCompanyLogo();
			loginpage.SetUserNamePassword(username, Password);

			if (!mainpage.isLogoDisplayed()) {
				throw new Exception("Main page is not displayed after login");
			}

			mainpage.clickFormulationRD();
			landingdashboardpage.waitForLoaderRemoval();
			// runs fro
			// landingdashboardpage.ClickOkOnAlertPopup();
			boolean result = true;

			try {
				result = landingdashboardpage.isLogoDisplayed();

			} catch (Exception e) {
				TriggerLogin(Role);
			}
			if (!result) {
				throw new Exception("**Login failed as the department dashboard page is not displayed**");
			}

		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}

	}

	public void login(String Role) throws Exception {

		try {
			switch (Role) {
			case "hod":
				TriggerLogin(utils.prop.getProperty("hod"));
				break;
			case "tl":
				TriggerLogin(utils.prop.getProperty("tl"));
				break;
			case "qa":
				TriggerLogin(utils.prop.getProperty("qa"));
				break;
			case "s1":
				TriggerLogin(utils.prop.getProperty("s1"));
				break;
			case "s2":
				TriggerLogin(utils.prop.getProperty("s2"));
				break;
			default:
				System.out.println("**invalid username**");
				driver.quit();
				break;
			}

		} catch (Exception e) {
			throw new Exception(e.getMessage());

		}

	}

	public void logout() {

		try {
			landingdashboardpage.ClickOnUserIcon();
			landingdashboardpage.ClickOnLogoutButton();

		} catch (Exception e) {
			utils.prop.getProperty("url");
			landingdashboardpage.ClickOnUserIcon();
			landingdashboardpage.ClickOnLogoutButton();
		}

	}

//	public void nodecreation(String NodeName, String ErrorORsuccessmessage, String PassStatement,
//			String FailStatement) {
//
//		ExtentTest PR = Extentreport.test.get().createNode(NodeName);
//		String erm = landingdashboardpage.GetTostMessage();
//		if (erm.contains(ErrorORsuccessmessage)) {
//			PR.log(Status.PASS, PassStatement);
//		} else {
//			PR.log(Status.FAIL, FailStatement);
//
//		}
//		PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
//	}

	public void nodecreation(String NodeName, String expectedMessage, String passMessage, String failMessage) {

		try {
			ExtentTest PR = Extentreport.test.get().createNode(NodeName);
			String actualMessage = landingdashboardpage.GetTostMessage();

			if (actualMessage.contains(expectedMessage)) {
				PR.log(Status.PASS, passMessage);

			} else {

				PR.log(Status.FAIL, failMessage + " | Actual: " + actualMessage + " | Expected: " + expectedMessage);

			}

			PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			landingdashboardpage.CloseTostMessage();
		} catch (Exception e) {

		}
	}

	public void nodecreation2(String NodeName, String expectedMessage, String passMessage, String failMessage) {

		try {
			ExtentTest PR = Extentreport.test.get().createNode(NodeName);

			String actualMessage = landingdashboardpage.GetTostMessage2();

			if (actualMessage.contains(expectedMessage)) {
				PR.log(Status.PASS, passMessage);

			} else {
				PR.log(Status.FAIL, failMessage + " | Actual: " + actualMessage + " | Expected: " + expectedMessage);

			}

			PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			landingdashboardpage.CloseTostMessage();
		} catch (Exception e) {
		}
	}

	public String getDataFromProparties(String Key) throws Exception {
		FileInputStream input = new FileInputStream(cons.Proparties_file);
		Properties pro = new Properties();
		pro.load(input);
		return pro.getProperty(Key);

	}

	public String getTodaysDate() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDateTime dateNow = LocalDateTime.now();
		return dateNow.format(date).toString();

	}

	public String getCurrentMonth() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("MMM");
		LocalDateTime dateNow = LocalDateTime.now();
		return dateNow.format(date).toString();
	}

	public String getCurrentYear() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("yyyy");
		LocalDateTime dateNow = LocalDateTime.now();
		return dateNow.format(date).toString();
	}

	public String getNextYear() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("yyyy");
		LocalDateTime dateNow = LocalDateTime.now().plusYears(1);
		return dateNow.format(date).toString();
	}

	public String getNextMonth() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("M");
		LocalDateTime dateNow = LocalDateTime.now().plusMonths(1);
		return dateNow.format(date).toString();
	}

	public String getTommorrowsDate() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDateTime dateNow = LocalDateTime.now().plusDays(1);
		return dateNow.format(date).toString();

	}

	public String getTodayDateNum() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("d");
		LocalDateTime dateNow = LocalDateTime.now();
		return dateNow.format(date).toString();

	}

	public static String getTodaysDateTime() {
		DateTimeFormatter date = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH:mm:ss");
		LocalDateTime dateNow = LocalDateTime.now();
		return dateNow.format(date).toString();
	}

	public String dateFormatter(String date1) {

		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		try {
			LocalDate date = LocalDate.parse(date1, inputFormatter);
			String formattedDate = date.format(outputFormatter);
			return formattedDate;

		} catch (DateTimeParseException e) {
			e.printStackTrace();
			return date1;
		}

	}

	public void createNodeWithStatus(String status, String nodeName, String message) throws IOException, AWTException {
		ExtentTest node = Extentreport.test.get().createNode(nodeName);
		if (status.equalsIgnoreCase("pass"))
			node.log(Status.PASS, message);
		else if (status.equalsIgnoreCase("info"))
			node.log(Status.INFO, message);
		else
			node.log(Status.FAIL, message);
		node.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
		// node.addScreenCaptureFromPath(DriverFactory.getScreenshot(message));
	}

	// Verify text
	public void assertTextEquals(String actualText, String expectedText, String context)
			throws IOException, AWTException {
		if (actualText.equalsIgnoreCase(expectedText)) {
			createNodeWithStatus("pass", context, "Text matched: '" + actualText + "'");
		} else {
			createNodeWithStatus("fail", context, "Expected: '" + expectedText + "', but found: '" + actualText + "'");
		}
	}

	// Verify text
	public void assertTextContains(String actualText, String expectedText, String context)
			throws IOException, AWTException {
		if (actualText.contains(expectedText)) {
			createNodeWithStatus("pass", context, "Text matched: '" + actualText + "'");
		} else {
			createNodeWithStatus("fail", context, "Expected: '" + expectedText + "', but found: '" + actualText + "'");
		}
	}

//	public void nodecreation(String NodeName, String ErrorORsuccessmessage, String PassStatement, String FailStatement,
//			String conditionargument, String conditionPassStatement, String conditionFailsStatement, String Page,
//			String method) {
//
//		String erm = landingdashboardpage.GetTostMessage();
//		ExtentTest PR = Extentreport.test.get().createNode(NodeName);
//
//		if (erm.contains(ErrorORsuccessmessage)) {
//			PR.log(Status.PASS, PassStatement);
//			PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
//			if (Page.method(conditionargument) == true) {
//				PR.log(Status.PASS, conditionPassStatement);
//
//			}
//		} else {
//			PR.log(Status.FAIL, conditionFailsStatement);
//
//		}
//		PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
//	}
}
/*
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 */
