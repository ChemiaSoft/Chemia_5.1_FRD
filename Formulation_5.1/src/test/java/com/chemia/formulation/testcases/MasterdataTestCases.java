package com.chemia.formulation.testcases;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.chemia.formulation.base.BaseTest;
import com.chemia.formulation.utils.ExcelUtilitys;
import com.chemia.formulation.utils.ExtentReportListeners;

public class MasterdataTestCases extends BaseTest {

	private Map<String, Object> dosageformdata, observationdata, Innovatordata, Stepsdata, Methodsdata, Embaddeddata;
	private String dkey = Extentreport.getTodaysDateTime();

	String[] FormTypes = { "Solid", "Liquid", "Semi Solids", "Miscellaneous" };
	String[] OBpars = { "Text", "Integer", "Decimal", "Date" };
	String[] StepNames = { "Step-1", "Step-2", "Step-3", "Step-4" };
	String[] MethodName = { "MFG Method-1", "MFG Method-2", "MFG Method-3" };
	String ExcelName = dkey + "Excel Template";
	private ExtentReportListeners test;

	private MasterdataTestCases() throws IOException {
		ExcelUtils = new ExcelUtilitys();
		dosageformdata = ExcelUtils.prepareRowData(cons.FRDTestData_File, "MasterData", 1);

	}

	@Test(priority = 0)
	public void TC_chemia_5_1_Validate_error_meassages_While_Creating_dosage_Form() throws IOException {

		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			leftmenu.NavigateToDosageFormPage();
			dosageformpage.ClickOnAddButton();
			dosageformpage.ClickOnSaveDosageFromButton();
			Thread.sleep(500);
			nodecreation("Clicking on Save button without mandatory data", "Kindly enter the Dosage Form",
					"error message is displayed when clicked on save button with out mandatory data",
					"error message is not displayed or displayed wrong error message");

			Eutil.refresh();
			dosageformpage.ClickOnAddButton();
			dosageformpage.EnterDosageFormName(dkey);
			Thread.sleep(500);
			dosageformpage.ClickOnSaveDosageFromButton();
			Thread.sleep(500);
			nodecreation("Clicking on Save button without selecting the form type", "Kindly select a Template Type",
					"error message is displayed when clicked on save button with out selecting the form type",
					"error message is not displayed or displayed wrong error message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 1)
	public void TC_chemia_5_1_Validateing_Creation_of_solid_Dosage_Form_Type() throws Exception {
		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			String DosageFormName = FormTypes[0] + "Dosage Form" + dkey;
			ExtentTest PR = Extentreport.test.get().createNode("Creating a " + FormTypes[0] + "Dosage Form");
			dosageformpage.CreateDosageForm(DosageFormName, FormTypes[0]);
			String erm = landingdashboardpage.GetTostMessage();
			if (erm.contains("Dosage form is saved successfully")) {
				PR.log(Status.PASS, DosageFormName + " is created");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				ExcelUtils.writeToExcel2(cons.FRDTestData_File, "MasterData", FormTypes[0], 1, DosageFormName);
				if (dosageformpage.CheckDosageFormCreated(DosageFormName) == true) {
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
					PR.log(Status.PASS, DosageFormName + " is displayed in the list");
				}
			} else {
				PR.log(Status.FAIL, "error message is not displayed or displayed wrong error message");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}
		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 2)
	public void TC_chemia_5_1_Validateing_Creation_of_Liquid_Dosage_Form_Type() throws Exception {
		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			String DosageFormName = FormTypes[1] + "Dosage Form" + dkey;
			ExtentTest PR = Extentreport.test.get().createNode("Creating a " + FormTypes[1] + "Dosage Form");
			dosageformpage.CreateDosageForm(DosageFormName, FormTypes[1]);
			String erm = landingdashboardpage.GetTostMessage();
			if (erm.contains("Dosage form is saved successfully")) {
				PR.log(Status.PASS, DosageFormName + " is created");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				ExcelUtils.writeToExcel2(cons.FRDTestData_File, "MasterData", FormTypes[1], 1, DosageFormName);
				if (dosageformpage.CheckDosageFormCreated(DosageFormName) == true) {
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
					PR.log(Status.PASS, DosageFormName + " is displayed in the list");
				}
			} else {
				PR.log(Status.FAIL, "error message is not displayed or displayed wrong error message");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}
		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 3)
	public void TC_chemia_5_1_Validateing_Creation_of_Semi_solid_Dosage_Form_Type() throws Exception {
		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			String DosageFormName = FormTypes[2] + "Dosage Form" + dkey;
			ExtentTest PR = Extentreport.test.get().createNode("Creating a " + FormTypes[2] + "Dosage Form");
			dosageformpage.CreateDosageForm(DosageFormName, FormTypes[2]);
			String erm = landingdashboardpage.GetTostMessage();
			if (erm.contains("Dosage form is saved successfully")) {
				PR.log(Status.PASS, DosageFormName + " is created");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				ExcelUtils.writeToExcel2(cons.FRDTestData_File, "MasterData", FormTypes[2], 1, DosageFormName);
				if (dosageformpage.CheckDosageFormCreated(DosageFormName) == true) {
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
					PR.log(Status.PASS, DosageFormName + " is displayed in the list");
				}
			} else {
				PR.log(Status.FAIL, "error message is not displayed or displayed wrong error message");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}
		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 4)
	public void TC_chemia_5_1_Validateing_Creation_of_Miscellaneous_Dosage_Form_Type() throws Exception {
		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			String DosageFormName = FormTypes[3] + "Dosage Form" + dkey;
			ExtentTest PR = Extentreport.test.get().createNode("Creating a " + FormTypes[3] + "Dosage Form");
			dosageformpage.CreateDosageForm(DosageFormName, FormTypes[3]);
			String erm = landingdashboardpage.GetTostMessage();
			if (erm.contains("Dosage form is saved successfully")) {
				PR.log(Status.PASS, DosageFormName + " is created");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				ExcelUtils.writeToExcel2(cons.FRDTestData_File, "MasterData", FormTypes[3], 1, DosageFormName);
				if (dosageformpage.CheckDosageFormCreated(DosageFormName) == true) {
					PR.log(Status.PASS, DosageFormName + " is displayed in the list");
				}
			} else {
				PR.log(Status.FAIL, "error message is not displayed or displayed wrong error message");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}
		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 5, dependsOnMethods = "TC_chemia_5_1_Validateing_Creation_of_solid_Dosage_Form_Type")
	public void TC_chemia_5_1_Validateing_Multiple_DosageFormName_WithSameName() throws Exception {
		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			String DosageFormName = FormTypes[0] + "Dosage Form" + dkey;
			dosageformpage.CreateDosageForm(DosageFormName, FormTypes[0]);
			nodecreation("Creating a duplicate Dosage Form", "Dosage Form Already Exist",
					"Error message is displayied proparly",
					"error message is not displayed or displayed wrong error message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 6, dependsOnMethods = "TC_chemia_5_1_Validateing_Creation_of_solid_Dosage_Form_Type")
	public void TC_chemia_5_1_Validateing_Disabling_And_enabling_of_FormType() {

		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			String DosageFormName = FormTypes[0] + "Dosage Form" + dkey;
			dosageformpage.ClickOnFormDisableButton(DosageFormName);
			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get().createNode("Disabling the Dosag Form");

			if (erm.contains("has been disabled")) {
				PR.log(Status.PASS, "Dosage Form Is disabled");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				if (dosageformpage.GetActiveColumn(DosageFormName) == true) {
					PR.log(Status.PASS, "Active column is displaying N after disableling");
				}
			} else {
				PR.log(Status.FAIL, "Form is not enabled or created ");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

			Eutil.refresh();
			dosageformpage.ClickOnFormEnableButton(DosageFormName);
			String erm2 = landingdashboardpage.GetTostMessage();
			ExtentTest PR2 = Extentreport.test.get().createNode("Enable the Dosage Form");

			if (erm2.contains("has been enabled")) {
				PR2.log(Status.PASS, "Dosage Form Is Enabled");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				if (dosageformpage.GetActiveColumn(DosageFormName) == false) {
					PR2.log(Status.PASS, "Active column is displaying Y after Enabling");
				}
			} else {
				PR2.log(Status.FAIL, "Form is not Disabled or created");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 7)
	public void TC_chemia_5_1_Validateing_Error_message_While_creating_textObservationParameters() {

		SoftAssert sa = new SoftAssert();
		try {
			String Paramname1 = OBpars[0] + " Parameter" + dkey;
			leftmenu.NavigateToObservationParametersPage();
			observationparameterpage.CreateObservationParameter(null, null, null, null, null, null, null, null);
			Thread.sleep(500);
			nodecreation("Clicked on save button with out anu mandatory Data", "Parameter Name",
					"Disaplyed proper error message", "Error message is not displayed (or) wrong message is displayed");

			observationparameterpage.CreateObservationParameter(Paramname1, null, null, null, null, null, null, null);
			Thread.sleep(500);
			nodecreation("Clicked on save button with only parameter name", "ParamDatatype",
					"Disaplyed proper error message", "Error message is not displayed (or) wrong message is displayed");

			observationparameterpage.CreateObservationParameter(Paramname1, OBpars[0], null, null, null, null, null,
					null);
			Thread.sleep(500);
			nodecreation("Clicked on save button Withou Length Catogory", "Length Category!",
					"Disaplyed proper error message", "Error message is not displayed (or) wrong message is displayed");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 8)
	public void TC_chemia_5_1_Validateing_Creation_Of_TextObservationParameter() {

		SoftAssert sa = new SoftAssert();
		try {
			String textParamname1 = OBpars[0] + " Parameter" + dkey;
			String textParamname2 = OBpars[0] + "L Parameter" + dkey;

			Eutil.refresh();
			observationparameterpage.CreateObservationParameter(textParamname1, OBpars[0], null, null, null, null, "S",
					"Created a text type observation parameter with length catagory 'S' ");
			Thread.sleep(500);
			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get()
					.createNode("Createing a text type observation parameter with length catagory 'S' ");

			if (erm.contains("New Observation Parameter")) {
				PR.log(Status.PASS, "Text Parameter is created");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				ExcelUtils.writeToExcel2(cons.FRDTestData_File, "MasterData", "Text_parameter_Name", 6, textParamname1);
				if (observationparameterpage.GetActiveColumn(textParamname1) == true) {
					PR.log(Status.PASS, "Created Text parameter is displaying in the list");
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR.log(Status.FAIL, "Created Text parameter is not displaying in the list");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

			Thread.sleep(1000);
			observationparameterpage.CreateObservationParameter(textParamname2, OBpars[0], null, null, null, null, "L",
					"Created a text type observation parameter with length catagory 'L' ");
			Thread.sleep(500);
			String erm2 = landingdashboardpage.GetTostMessage();
			ExtentTest PR2 = Extentreport.test.get()
					.createNode("Createing a text type observation parameter with length catagory 'L' ");

			if (erm2.contains("New Observation Parameter")) {
				PR2.log(Status.PASS, "Text Parameter is created");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				if (observationparameterpage.GetActiveColumn(textParamname1) == true) {
					PR2.log(Status.PASS, "Created Text parameter is displaying in the list");
					PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR2.log(Status.FAIL, "Created Text parameter is not displaying in the list");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 9)
	public void TC_chemia_5_1_Validateing_Error_message_While_creating_IntegerOrDecimalObservationParameters() {

		SoftAssert sa = new SoftAssert();
		try {
			String Paramname1 = OBpars[1] + " Parameter" + dkey;

			leftmenu.NavigateToObservationParametersPage();

			try {
				observationparameterpage.CreateObservationParameter(Paramname1, OBpars[1], null, null, null, "Y", null,
						"Created a integer type observation parameter");
				Thread.sleep(500);
				nodecreation("With out ranges", "Enter the Ranges", "Disaplyed poppar message",
						"Error message is not displayed (or) wrong message is displayed");
			} catch (Exception e) {

				sa.fail("Context:" + e.getMessage());
				e.printStackTrace();

			}

			Eutil.refresh();
			try {
				observationparameterpage.CreateObservationParameter(Paramname1, OBpars[1], null, 4, 5, "Y", null,
						"Created a integer type observation parameter");
				Thread.sleep(500);
				nodecreation("With Lower range greater then upper range", "less than Upper Range",
						"Disaplyed poppar message", "Error message is not displayed (or) wrong message is displayed");
			} catch (Exception e) {

				sa.fail("Context:" + e.getMessage());
				e.printStackTrace();
			}

			try {
				observationparameterpage.clickoncancelbutton();
				observationparameterpage.CreateObservationParameter(Paramname1, OBpars[1], null, null, 5, "Y", null,
						"Created a integer type observation parameter");
				Thread.sleep(500);
				nodecreation("With only Lower range", "Enter Both Ranges", "Disaplyed poppar message",
						"Error message is not displayed (or) wrong message is displayed");
			} catch (Exception e) {
				sa.fail("Context:" + e.getMessage());
				e.printStackTrace();
			}

			try {
				observationparameterpage.clickoncancelbutton();
				observationparameterpage.CreateObservationParameter(Paramname1, OBpars[1], null, 5, null, "Y", null,
						"Created a integer type observation parameter");
				Thread.sleep(500);
				nodecreation("With only upper range", "Enter Both Ranges", "Disaplyed poppar message",
						"Error message is not displayed (or) wrong message is displayed");
			} catch (Exception e) {
				sa.fail("Context:" + e.getMessage());
				e.printStackTrace();
			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 10)
	public void TC_chemia_5_1_Validateing_Creation_Of_IntegerObservationParameter() {

		SoftAssert sa = new SoftAssert();
		try {
			String Paramname1 = OBpars[1] + "Y Parameter" + dkey;
			String Paramname2 = OBpars[1] + " Parameter" + dkey;
			Eutil.refresh();
			observationparameterpage.CreateObservationParameter(Paramname2, OBpars[1], null, null, null, "N", null,
					"Created a Integer type observation parameter with No range");
			Thread.sleep(500);
			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get()
					.createNode("Created a Integer type observation parameter with No range");

			if (erm.contains("New Observation Parameter")) {
				PR.log(Status.PASS, "Integer Parameter is created");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				ExcelUtils.writeToExcel2(cons.FRDTestData_File, "MasterData", "Integer_parameter_Name", 6, Paramname2);
				if (observationparameterpage.GetActiveColumn(Paramname2) == true) {
					PR.log(Status.PASS, "Created Integer parameter is displaying in the list");
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR.log(Status.FAIL, "Created Integer parameter is not displaying in the list");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

			Eutil.refresh();
			observationparameterpage.CreateObservationParameter(Paramname1, OBpars[1], "gm", 50, 30, "Y", null,
					"Created a Integer type observation parameter with range");
			Thread.sleep(500);
			String erm2 = landingdashboardpage.GetTostMessage();
			ExtentTest PR2 = Extentreport.test.get()
					.createNode("Createing a Integer type observation parameter with range");

			if (erm2.contains("New Observation Parameter")) {
				PR2.log(Status.PASS, "Integer Parameter is created");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				if (observationparameterpage.GetActiveColumn(Paramname1) == true) {
					PR2.log(Status.PASS, "Created Integer parameter is displaying in the list");
					PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR2.log(Status.FAIL, "Created Integer parameter is not displaying in the list");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 11)
	public void TC_chemia_5_1_Validateing_Creation_Of_DecimalObservationParameter() {

		SoftAssert sa = new SoftAssert();
		try {
			String Paramname1 = OBpars[2] + "Y Parameter" + dkey;
			String Paramname2 = OBpars[2] + " Parameter" + dkey;
			Eutil.refresh();
			observationparameterpage.CreateObservationParameter(Paramname2, OBpars[2], null, null, null, "N", null,
					"Created a Decimal type observation parameter with No range");
			Thread.sleep(500);
			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get()
					.createNode("Created a Decimal type observation parameter with No range");

			if (erm.contains("New Observation Parameter")) {
				PR.log(Status.PASS, "Decimal Parameter is created");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				ExcelUtils.writeToExcel2(cons.FRDTestData_File, "MasterData", "Decimal_parameter_Name", 6, Paramname2);
				if (observationparameterpage.GetActiveColumn(Paramname2) == true) {
					PR.log(Status.PASS, "Created Decimal parameter is displaying in the list");
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR.log(Status.FAIL, "Created Decimal parameter is not displaying in the list");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

			Eutil.refresh();
			observationparameterpage.CreateObservationParameter(Paramname1, OBpars[2], "gm", 50, 30, "Y", null,
					"Created a Decimal type observation parameter with range");
			Thread.sleep(500);
			String erm2 = landingdashboardpage.GetTostMessage();
			ExtentTest PR2 = Extentreport.test.get()
					.createNode("Createing a Decimal type observation parameter with range");

			if (erm2.contains("New Observation Parameter")) {
				PR2.log(Status.PASS, "Decimal Parameter is created");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				if (observationparameterpage.GetActiveColumn(Paramname1) == true) {
					PR2.log(Status.PASS, "Created Decimal parameter is displaying in the list");
					PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR2.log(Status.FAIL, "Created Decimal parameter is not displaying in the list");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 12)
	public void TC_chemia_5_1_Validateing_Creation_Of_DateObservationParameter() {

		SoftAssert sa = new SoftAssert();
		try {
			String Paramname = OBpars[3] + " Parameter" + dkey;

			Eutil.refresh();
			observationparameterpage.CreateObservationParameter(Paramname, OBpars[3], null, null, null, null, null,
					"Created a date type observation parameter");
			Thread.sleep(500);
			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get().createNode("Created a Date type observation parameter");

			if (erm.contains("New Observation Parameter")) {
				PR.log(Status.PASS, "date Parameter is created");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				ExcelUtils.writeToExcel2(cons.FRDTestData_File, "MasterData", "Date_parameter_Name", 6, Paramname);
				if (observationparameterpage.GetActiveColumn(Paramname) == true) {
					PR.log(Status.PASS, "Created date parameter is displaying in the list");
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR.log(Status.FAIL, "Created date parameter is not displaying in the list");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 13, dependsOnMethods = "TC_chemia_5_1_Validateing_Creation_Of_DateObservationParameter")
	public void TC_chemia_5_1_Validateing_EnablingAndDisabling_ObservationParameter() {

		SoftAssert sa = new SoftAssert();
		try {
			String Paramname = OBpars[3] + " Parameter" + dkey;

			Eutil.refresh();
			observationparameterpage.Disable_observationParameter(Paramname);
			Thread.sleep(500);
			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get().createNode("Disabling the Observation parameter");
			if (erm.contains("has been disabled")) {
				PR.log(Status.PASS, "Observation parameter is disabled");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				if (observationparameterpage.GetActiveColumn(Paramname) == false) {
					PR.log(Status.PASS, "Observation Parameter is disabled & Active column is changed to N");
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR.log(Status.FAIL, "Parameter is not disabled or wrong error message is displayed");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

			Eutil.refresh();
			observationparameterpage.ClickOnEnableButton(Paramname);
			Thread.sleep(500);
			String erm2 = landingdashboardpage.GetTostMessage();
			ExtentTest PR2 = Extentreport.test.get().createNode("Enabling the Observation parameter");
			if (erm2.contains("has been enabled")) {
				PR2.log(Status.PASS, "Observation parameter is Enabled");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				if (observationparameterpage.GetActiveColumn(Paramname) == true) {
					PR2.log(Status.PASS, "Observation Parameter is Enabled & Active column is changed to Y");
					PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR2.log(Status.FAIL, "Parameter is not disabled or wrong error message is displayed");
				PR2.log(Status.INFO, "Error message: " + erm2);
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 14)
	public void TC_chemia_5_1_Validateing_Error_Message_while_Adding_ExceltoTheApplication() {
		SoftAssert sa = new SoftAssert();
		try {
			leftmenu.NavigateToEmbeddedExcelTemplatePage();
			embadedexcelpage.ClickOnAddExcelButton();
			Thread.sleep(1000);
			embadedexcelpage.ClickOnsaveExcelButton();
			Thread.sleep(500);
			nodecreation("Clicking on Save button without mandatory data", "Please select all mandatory fields",
					"error message is displayed when clicked on save button with out mandatory data",
					"error message is not displayed or displayed wrong error message");

			Thread.sleep(1000);
			embadedexcelpage.EnterTemplateName("Template-1");
			embadedexcelpage.ClickOnsaveExcelButton();
			Thread.sleep(500);
			nodecreation("Clicking on Save button without excel upload", "Please select all mandatory fields",
					"error message is displayed when clicked on save button with out excel file upload ",
					"error message is not displayed or displayed wrong error message");

			Thread.sleep(1000);
			embadedexcelpage.Uploadfile(cons.Upload_Excel_File);
			Thread.sleep(1000);
			embadedexcelpage.ClickOnremoveExcelButton();
			Thread.sleep(1000);
			embadedexcelpage.ClickOnsaveExcelButton();
			nodecreation("Clicking on Save button after removeing the uploaded file",
					"Please select all mandatory fields",
					"error message is displayed when clicked on save button after removeing the excel file",
					"error message is not displayed or displayed wrong error message");

			Eutil.refresh();
			embadedexcelpage.ClickOnAddExcelButton();
			Thread.sleep(1000);
			embadedexcelpage.EnterTemplateName("Template-1");
			Thread.sleep(500);
			embadedexcelpage.Uploadfile(cons.Upload_Imeage_File);
			Thread.sleep(500);
			nodecreation("Trying upload Imeage file to the excel", "Invalid File Type",
					"error message is displayed when when selected Imeage file ",
					"error message is not displayed or displayed wrong error message");

			Eutil.refresh();
			embadedexcelpage.ClickOnAddExcelButton();
			Thread.sleep(1000);
			embadedexcelpage.EnterTemplateName("Template-1");
			Thread.sleep(500);
			embadedexcelpage.Uploadfile(cons.Upload_PDF_File);
			Thread.sleep(500);
			nodecreation("Trying upload PDF file to the excel", "Invalid File Type",
					"error message is displayed when when selected PDF file ",
					"error message is not displayed or displayed wrong error message");

			Eutil.refresh();
			embadedexcelpage.ClickOnAddExcelButton();
			Thread.sleep(1000);
			embadedexcelpage.EnterTemplateName("Template-1");
			Thread.sleep(500);
			embadedexcelpage.Uploadfile(cons.UPload_Word_File);
			Thread.sleep(500);
			nodecreation("Trying upload Word file to the excel", "Invalid File Type",
					"error message is displayed when when selected Word file ",
					"error message is not displayed or displayed wrong error message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 15)
	public void TC_chemia_5_1_Validateing_Creating_embadded_ExcelFile() {
		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			embadedexcelpage.CreateExcelTemplate(ExcelName, cons.Upload_Excel_File);
			Thread.sleep(500);
			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get().createNode("Creating an excel temaplte");

			if (erm.contains("added successfully")) {
				PR.log(Status.PASS, "Embadded Excal is created");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				ExcelUtils.writeToExcel2(cons.FRDTestData_File, "MasterData", "Template_Name", 16, ExcelName);
				if (embadedexcelpage.GetActiveColumn(ExcelName) == true) {
					PR.log(Status.PASS, "Created excel template is displaying in the list");
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR.log(Status.FAIL, "Created excel template is not displaying in the list");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 16, dependsOnMethods = "TC_chemia_5_1_Validateing_Creating_embadded_ExcelFile")
	public void TC_chemia_5_1_Validateing_Creating_multiple_Templates_WithSameName() {
		SoftAssert sa = new SoftAssert();
		try {
			String ExcelName = dkey + "Excel Template";
			Eutil.refresh();
			embadedexcelpage.CreateExcelTemplate(ExcelName, cons.Upload_Excel_File);
			Thread.sleep(500);
			nodecreation("Try to create multiple excel templates with same name",
					"Template with this name already exist",
					"error message is displayed when clicked on save button after removeing the excel file",
					"error message is not displayed or displayed wrong error message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 17, dependsOnMethods = "TC_chemia_5_1_Validateing_Creating_embadded_ExcelFile")
	public void TC_chemia_5_1_Validateing_EnableAndDisable_Template() {
		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			embadedexcelpage.DisableTemplate(ExcelName);
			Thread.sleep(500);
			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get().createNode("Disableing the embadded excel");

			if (erm.contains("disabled successfully")) {
				PR.log(Status.PASS, "Excel Template is disabled");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				if (embadedexcelpage.GetActiveColumn(ExcelName) == false) {
					PR.log(Status.PASS, "Embadded Excel is disabled & Active column is changed to N");
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR.log(Status.FAIL, "Excel is not disabled or wrong error message is displayed");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

			Eutil.refresh();
			embadedexcelpage.EnableTemplate(ExcelName);
			Thread.sleep(500);
			String erm1 = landingdashboardpage.GetTostMessage();
			ExtentTest PR1 = Extentreport.test.get().createNode("Enabling the embadded excel");

			if (erm1.contains("enabled successfully")) {
				PR1.log(Status.PASS, "Excel is enbaled");
				if (embadedexcelpage.GetActiveColumn(ExcelName) == true) {
					PR1.log(Status.PASS, "Embadded Excel is Enabled & Active column is changed to Y");
					PR1.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR1.log(Status.FAIL, "Excel is not enabled or wrong error message is displayed");
				PR1.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 18)
	public void TC_chemia_5_1_Validateing_Error_Message_while_Adding_InnovatorCharaters() {
		SoftAssert sa = new SoftAssert();
		try {

			leftmenu.NavigateToInnovatorParameterPage();
			Thread.sleep(1000);
			innovatorparameterpage.ClickOnShowButton();
			Thread.sleep(500);
			nodecreation("Clickng on show button without selecting the dosage form", "Kindly Select",
					"Error message is displayed when clicked on show button without selecting the dosage form",
					"Error message is not displayed OR wrong error message is displayed ");

			Eutil.refresh();
			innovatorparameterpage.SelectDosageForm(FormTypes[0]);
			innovatorparameterpage.ClickOnAddbutton();
			innovatorparameterpage.ClickOnSaveParameterButton();
			Thread.sleep(500);
			nodecreation("Clicked on save button without selecting the observation parameters",
					"At least one observation parameter",
					"Error message is displayed when clicked on save button without selecting observation parameter",
					"Error message is not displayed OR wrong error message is displayed ");

			Eutil.refresh();
			innovatorparameterpage.SelectDosageForm(FormTypes[0]);
			innovatorparameterpage.ClickOnAddbutton();
			innovatorparameterpage.SelectObservationparameter(1);
			innovatorparameterpage.ClickOnSaveParameterButton();
			Thread.sleep(500);
			nodecreation("Clicked on save button without selecting the mandatroy option for observation parameter",
					"Please select a value for Mandatory Flag",
					"Error message is displayed when clicked on save button without selecting mandatory option for observation parameter",
					"Error message is not displayed OR wrong error message is displayed ");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 19, dependsOnMethods = { "TC_chemia_5_1_Validateing_Creation_of_solid_Dosage_Form_Type",
			"TC_chemia_5_1_Validateing_Creation_Of_TextObservationParameter",
			"TC_chemia_5_1_Validateing_Creation_Of_IntegerObservationParameter",
			"TC_chemia_5_1_Validateing_Creation_Of_DecimalObservationParameter",
			"TC_chemia_5_1_Validateing_Creation_Of_DateObservationParameter" })
	public void TC_chemia_5_1_Validateing__Adding_All_observationParametrs_To_InnovatorCharater() {
		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			innovatorparameterpage.SelectDosageForm(FormTypes[0] + "Dosage Form" + dkey);
			innovatorparameterpage.ClickOnAddbutton();
			for (int i = 0; i <= OBpars.length - 1; i++) {
				innovatorparameterpage.SelectParameterstoadd(OBpars[i] + " Parameter" + dkey, 1);

			}
			innovatorparameterpage.ClickOnSaveParameterButton();
			Thread.sleep(1000);
			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get()
					.createNode("Adding all types of observation parameters to the Innovator Charater");

			if (erm.contains("Parameter has been added")) {
				PR.log(Status.PASS, "Observation Parameters are added to the innovator");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				String parameter = innovatorparameterpage.GetParamNamecolumn(2);
				if (Arrays.asList(OBpars).contains(parameter)) {
					PR.log(Status.PASS, "Added parameter is displaying in the list for the innovator");
				} else {
					PR.log(Status.INFO, "Added parameter is not displaying in the list for the innovator");

				}
			} else {
				PR.log(Status.FAIL, "Excel is not disabled or wrong error message is displayed");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 20, dependsOnMethods = "TC_chemia_5_1_Validateing__Adding_All_observationParametrs_To_InnovatorCharater")
	public void TC_chemia_5_1_Validateing_MandataingAndUnmandating_ObservationParameter() {
		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			innovatorparameterpage.SelectDosageForm(FormTypes[0] + "Dosage Form" + dkey);
			innovatorparameterpage.clickontooglebutton(1);
			nodecreation("Mandating the Observation parameter", "has been update",
					"Toggle button is working parameter is mandated ", "Toggle button is not working proparly");

			Thread.sleep(2000);
			innovatorparameterpage.clickontooglebutton(1);
			nodecreation("UnMandating the Observation parameter", "has been update",
					"Toggle button is working parameter is unmandated ", "Toggle button is not working proparly");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 21, dependsOnMethods = "TC_chemia_5_1_Validateing__Adding_All_observationParametrs_To_InnovatorCharater")
	public void TC_chemia_5_1_Validateing_Inserting_ObservationParemter_to_innovatorcharater() {
		SoftAssert sa = new SoftAssert();
		try {
			String InSertParameter = "Manufacturer";
			Eutil.refresh();
			innovatorparameterpage.SelectDosageForm(FormTypes[0] + "Dosage Form" + dkey);
			Thread.sleep(500);
			innovatorparameterpage.insertObservationParametet(2, InSertParameter, 1);

			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get()
					.createNode("Insearting the Observation parameter to the innovator charactor");

			if (erm.contains("Parameter has been added")) {
				PR.log(Status.PASS, "Observation Parameter is insearted to the innovator");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				String parameter = innovatorparameterpage.GetParamNamecolumn(2);
				if (InSertParameter.equals(parameter)) {
					PR.log(Status.PASS, "Insearted parameter is displaying in the list for the innovator");
				} else {
					PR.log(Status.INFO, "Insearted parameter is not displaying in the list for the innovator");

				}
			} else {
				PR.log(Status.FAIL, "Insearted observation parameter is not displaying in the list");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 22, dependsOnMethods = "TC_chemia_5_1_Validateing_Inserting_ObservationParemter_to_innovatorcharater")
	public void TC_chemia_5_1_Validateing_Removeing_ObservationParemter_From_innovatorcharater() {
		SoftAssert sa = new SoftAssert();
		try {
			String RemovedParameter = "Brand name";
			Eutil.refresh();
			innovatorparameterpage.SelectDosageForm(FormTypes[0] + "Dosage Form" + dkey);
			Thread.sleep(500);
			innovatorparameterpage.RemoveObservationParameter(2);
			Thread.sleep(500);
			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get()
					.createNode("Removeing the Observation parameter to the innovator charactor");

			if (erm.contains("Parameter has been removed")) {
				PR.log(Status.PASS, "Observation Parameter is Removed from the innovator");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				String parameter = innovatorparameterpage.GetParamNamecolumn(2);
				if (RemovedParameter.equals(parameter)) {
					PR.log(Status.INFO, "Removed parameter is displaying in the list for the innovator");
				} else {
					PR.log(Status.PASS, "Removed parameter is not displaying in the list for the innovator");

				}
			} else {
				PR.log(Status.FAIL, "Removed observation parameter is displaying in the list");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 23)
	public void TC_chemia_5_1_Validate_error_meassages_On_manfacturing_Steps() throws Exception {

		SoftAssert sa = new SoftAssert();
		try {

			leftmenu.NavigateToManufacturingStepsPage();
			Thread.sleep(1000);
			manfacturingstepspage.ClickDisableStepButton();
			Thread.sleep(500);
			nodecreation("Clicking on disable button without selecting the step", "Select Step Name",
					"Error message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

			Eutil.refresh();
			manfacturingstepspage.ClickAddStepButton();
			Thread.sleep(1000);
			manfacturingstepspage.ClickonSaveStepButton();
			Thread.sleep(500);
			nodecreation("Clicking on save button without step name", "Kindly Enter MFG Step",
					"Error message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

			Eutil.refresh();
			manfacturingstepspage.ClickAddStepButton();
			Thread.sleep(1000);
			manfacturingstepspage.EnterStepName("Compression");
			manfacturingstepspage.ClickonSaveStepButton();
			Thread.sleep(500);
			nodecreation("Creating mutiple steps with same name", "Step name already exists",
					"Error message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

			Eutil.refresh();
			manfacturingstepspage.SelectStepFromDropDown("Compression");
			manfacturingstepspage.CilckonAddObsPareButton();
			Thread.sleep(1000);
			manfacturingstepspage.ClickOnSaveParameterButton();
			Thread.sleep(500);
			nodecreation("Clicking on save button without selecting observation parameters",
					"At least one observation parameter", "Error message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 24)
	public void TC_Chemia_5_1_Validating_Creating_ManfacturingStep() throws Exception {

		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			manfacturingstepspage.ClickAddStepButton();
			manfacturingstepspage.EnterStepName(StepNames[0] + dkey);
			manfacturingstepspage.ClickonSaveStepButton();
			for (int i = 0; i <= OBpars.length - 1; i++) {
				manfacturingstepspage.SelectParameterstoadd(OBpars[i] + " Parameter" + dkey, 1);
			}
			manfacturingstepspage.ClickOnSaveParameterButton();
			Thread.sleep(500);
			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get().createNode("Creating a manfacturing step");

			if (erm.contains("Parameter has been added")) {
				manfacturingstepspage.SelectStepFromDropDown(StepNames[0] + dkey);
				if (manfacturingstepspage.getparametercolumn(2).contains("Area Humidity")) {
					PR.log(Status.PASS, "Step Created & Default parameters are added ");
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

				} else {
					PR.log(Status.INFO, "Step Created & But default parameers are not added");
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR.log(Status.FAIL, "Step Is not created (OR) Success message displayed wrongly");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

			for (int i = 1; i <= StepNames.length - 1; i++) {

				Eutil.refresh();
				manfacturingstepspage.ClickAddStepButton();
				manfacturingstepspage.EnterStepName(StepNames[i] + dkey);
				manfacturingstepspage.ClickonSaveStepButton();
				for (int j = 0; j <= OBpars.length - 1; j++) {
					manfacturingstepspage.SelectParameterstoadd(OBpars[j] + " Parameter" + dkey, 1);
				}
				manfacturingstepspage.ClickOnSaveParameterButton();

			}
		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 25, dependsOnMethods = "TC_Chemia_5_1_Validating_Creating_ManfacturingStep")
	public void TC_Chemia_5_1_Validating_AddingAndEditing_ProceduretotheStep() throws Exception {
		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			manfacturingstepspage.SelectStepFromDropDown(StepNames[0] + dkey);
			manfacturingstepspage.ClickOnaddprocedurebutton();
			manfacturingstepspage.ClickOnsaveProc_OR_obser_button();
			Thread.sleep(500);
			nodecreation2("Clicking on save button without procedure", "Please enter the Procedure!",
					"Success message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

			Eutil.refresh();
			manfacturingstepspage.SelectStepFromDropDown(StepNames[0] + dkey);
			manfacturingstepspage.AddProcedure("Default procedure is added for testing purpose");
			Thread.sleep(500);
			nodecreation("Adding Procedure to the Step", "Procedure is saved successfully",
					"Success message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

			Eutil.refresh();
			manfacturingstepspage.SelectStepFromDropDown(StepNames[0] + dkey);
			manfacturingstepspage.editProcedure("Default procedure is edited for testing purpose");
			Thread.sleep(500);
			nodecreation("editing Procedure of the Step", "Procedure is saved successfully",
					"Success message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 26, dependsOnMethods = "TC_Chemia_5_1_Validating_Creating_ManfacturingStep")
	public void TC_Chemia_5_1_Validating_AddingAndEditing_ObservationtotheStep() throws Exception {
		SoftAssert sa = new SoftAssert();
		try {

			Eutil.refresh();
			manfacturingstepspage.SelectStepFromDropDown(StepNames[0] + dkey);
			manfacturingstepspage.ClickOnaddObservationbutton();
			manfacturingstepspage.ClickOnsaveProc_OR_obser_button();
			Thread.sleep(500);
			nodecreation2("Clicking on save button without Observation", "Please enter the Observation!",
					"Success message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

			Eutil.refresh();
			manfacturingstepspage.SelectStepFromDropDown(StepNames[0] + dkey);
			manfacturingstepspage.AddObservation("Default Observation is added for testing purpose");
			Thread.sleep(500);
			nodecreation("Adding Observation to the Step", "Observation is saved successfully",
					"Success message is displaying proparly",
					"Success message is not displayed (or) displayed wrong error message ");

			Eutil.refresh();
			manfacturingstepspage.SelectStepFromDropDown(StepNames[0] + dkey);
			manfacturingstepspage.EditObservation("Default Observation is edited for testing purpose");
			Thread.sleep(500);
			nodecreation("editing Observation of the Step", "Observation is saved successfully",
					"Success message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 27, dependsOnMethods = { "TC_Chemia_5_1_Validating_Creating_ManfacturingStep",
			"TC_chemia_5_1_Validateing_Creating_embadded_ExcelFile" })
	public void TC_Chemia_5_1_Validating_StepExcelFunctionalitys() throws Exception {

		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			manfacturingstepspage.SelectStepFromDropDown(StepNames[0] + dkey);
			manfacturingstepspage.ClickStepExcelButton();
			manfacturingstepspage.ClickSaveTemplateButton();
			Thread.sleep(500);
			nodecreation2("Clicking on Save button without seleting excel template",
					"Please select a valid Excel template", "Error message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

			Thread.sleep(1000);
			manfacturingstepspage.selectTemplate(ExcelName);
			manfacturingstepspage.ClickSaveTemplateButton();
			Thread.sleep(500);
			nodecreation("Adding Excel to the step", "Excel Template Added Successfully to Step",
					"message is displaying proparly", "message is not displayed (or) displayed wrong error message ");

			Eutil.refresh();
			manfacturingstepspage.SelectStepFromDropDown(StepNames[0] + dkey);
			manfacturingstepspage.clickExcelPreviewButton();
			ExtentTest PR = Extentreport.test.get().createNode("Preview Temaplte popup");
			if (manfacturingstepspage.Previewtemplatepopup()) {
				PR.log(Status.PASS, "Added excel is displayed in Pre-template popup ");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR.log(Status.FAIL, "Added excel is not displaying in Pre-template popup");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			manfacturingstepspage.ClickPreviewtemplatepopupCloseButton();
			Thread.sleep(1000);
			manfacturingstepspage.removeExceltemplate();
			Thread.sleep(500);
			nodecreation("Removeing excel template of the step", "Excel Template Removed Successfully",
					"Success message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 28, dependsOnMethods = "TC_Chemia_5_1_Validating_Creating_ManfacturingStep")
	public void TC_Chemia_5_1_Validating_DisableAndEnableStep() throws Exception {

		SoftAssert sa = new SoftAssert();
		try {
			Eutil.refresh();
			manfacturingstepspage.SelectStepFromDropDown(StepNames[0] + dkey);
			manfacturingstepspage.ClickDisableStepButton();
			Thread.sleep(500);
			nodecreation("Disabling the step", "Disabled successfully", "Success message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

			Eutil.refresh();
			manfacturingstepspage.SelectStepFromDropDown(StepNames[0] + dkey);
			manfacturingstepspage.ClickEnableStepButton();
			Thread.sleep(500);
			nodecreation("Disabling the step", "Enabled successfully", "Success message is displaying proparly",
					"Error message is not displayed (or) displayed wrong error message ");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 29)
	public void TC_Chemia_5_1_Validate_error_meassages_On_manfacturingmethods() throws Exception {

		SoftAssert sa = new SoftAssert();
		try {

			leftmenu.NavigateToManfacturingMethodPage();
			manfacturingmethodspage.clickaddmethodbutton();
			manfacturingmethodspage.clickOnSaveMethodButton();
			Thread.sleep(500);
			nodecreation("Clicking on save button without Selecting the Dosage Form", "Kindly Enter Dosage Form",
					"Error message displayed proparly",
					"Error message is not displayed (or) Wrong errror message is displayed");

			Thread.sleep(1000);
			manfacturingmethodspage.clickDosageFormDropdownpopup();
			manfacturingmethodspage.selectdosageform(FormTypes[0] + "Dosage Form" + dkey);
			manfacturingmethodspage.clickOnSaveMethodButton();
			Thread.sleep(500);
			nodecreation("Clicking on save button without MFG Method Name", "Kindly Enter Process",
					"Error message displayed proparly",
					"Error message is not displayed (or) Wrong errror message is displayed");

			Eutil.refresh();
			manfacturingmethodspage.SelectMethodCheckBox(1);
			manfacturingmethodspage.clickOnStepsButton();
			manfacturingmethodspage.ClickOnRemoveStepButton();
			Thread.sleep(500);
			nodecreation("Clicking on Remove button without secting steps", "Kindly Select Process",
					"Error message displayed proparly",
					"Error message is not displayed (or) Wrong errror message is displayed");

			Thread.sleep(3000);
			manfacturingmethodspage.clickOnAddMFGStepButton();
			manfacturingmethodspage.ClickOnSaveStepButton();
			Thread.sleep(500);
			nodecreation("Clicking on save button without WithOut Selecting Steps", "Kindly Select Process",
					"Error message displayed proparly",
					"Error message is not displayed (or) Wrong errror message is displayed");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 30, dependsOnMethods = "TC_chemia_5_1_Validateing_Creation_of_solid_Dosage_Form_Type")
	public void TC_Chemia_5_1_Validate_Creating_Manfacturing_Method() {

		SoftAssert sa = new SoftAssert();
		String Form_Type = FormTypes[0] + "Dosage Form" + dkey;
		String Method_Name = MethodName[0] + dkey;
		try {
			Eutil.refresh();
			manfacturingmethodspage.CreateMethod(Form_Type, Method_Name);

			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get().createNode("Creating a Manfacturing Method to a dosage form");

			if (erm.contains("New Manufacturing Method has been added")) {
				PR.log(Status.PASS, Method_Name + "method is created to the dosage form " + Form_Type);
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				if (manfacturingmethodspage.CheckMethodCreated(Form_Type, Method_Name)) {
					PR.log(Status.PASS, Method_Name + " is displayed in the list");
				}
			} else {
				PR.log(Status.FAIL, "error message is not displayed or displayed wrong error message");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

			Eutil.refresh();
			manfacturingmethodspage.CreateMethod(Form_Type, Method_Name);
			nodecreation("Trying to create multiple methods with same name for same dosage form",
					"Manufacturing Method Already Exist for the Product Type", "Error Message dispalyed proparly",
					"Error message is not displayed (or) displayed erong error message");

			for (int i = 1; i <= MethodName.length - 1; i++) {
				manfacturingmethodspage.CreateMethod(Form_Type, MethodName[i] + dkey);
			}

		} catch (Exception e) {
			sa.fail("Context :" + e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 31, dependsOnMethods = "TC_Chemia_5_1_Validate_Creating_Manfacturing_Method")
	public void TC_Chemia_5_1_Validate_Adding_Steps_To_ManfactiringMethod() throws Exception {

		SoftAssert sa = new SoftAssert();
		String Form_Type = FormTypes[0] + "Dosage Form" + dkey;
		String Method_Name = MethodName[0] + dkey;
		try {
			Eutil.refresh();
			manfacturingmethodspage.SelectDosageFormOnpage(Form_Type);
			for (int i = 0; i <= MethodName.length - 1; i++) {
				String mname = manfacturingmethodspage.GetMethodNamecolumn(i + 1);
				if (mname.equals(Method_Name)) {
					manfacturingmethodspage.SelectMethodCheckBox(i + 1);
					break;
				}

			}
			manfacturingmethodspage.clickOnStepsButton();
			manfacturingmethodspage.clickOnAddMFGStepButton();

			for (int i = 0; i <= StepNames.length - 1; i++) {
				manfacturingmethodspage.SeachStepName(StepNames[i] + dkey);
				manfacturingmethodspage.CheckStepCheckBoxonpopup(1);

			}
			manfacturingmethodspage.ClickOnSaveStepButton();

			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get().createNode("Adding Steps to the method");
			if (erm.contains("Step(s) has been added")) {
				PR.log(Status.PASS, "Steps are added the method");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			} else {
				PR.log(Status.FAIL, "error message is not displayed or displayed wrong error message");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context :" + e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 32, dependsOnMethods = "TC_Chemia_5_1_Validate_Adding_Steps_To_ManfactiringMethod")
	public void TC_Chemia_5_1_Validate_Insearting_step_to_Manfacturing_method() {

		SoftAssert sa = new SoftAssert();
		String Form_Type = FormTypes[0] + "Dosage Form" + dkey;
		String Method_Name = MethodName[0] + dkey;

		try {
			Eutil.refresh();
			manfacturingmethodspage.SelectDosageFormOnpage(Form_Type);
			for (int i = 0; i <= MethodName.length; i++) {
				String mname = manfacturingmethodspage.GetMethodNamecolumn(i + 1);
				if (mname.equals(Method_Name)) {
					manfacturingmethodspage.SelectMethodCheckBox(i + 1);
					break;
				}

			}
			manfacturingmethodspage.clickOnStepsButton();
			Thread.sleep(1000);
			manfacturingmethodspage.CheckStepNamecheckboxonpoup(2);
			manfacturingmethodspage.ClickOnInseartStepButton();
			Thread.sleep(1000);
			manfacturingmethodspage.CheckStepCheckBoxonpopup(1);
			manfacturingmethodspage.ClickOnSaveStepButton();

			String erm = landingdashboardpage.GetTostMessage();
			ExtentTest PR = Extentreport.test.get().createNode("Insert Steps to the method");
			if (erm.contains("Step(s) has been inserted")) {
				PR.log(Status.PASS, "Steps are added the method");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			} else {
				PR.log(Status.FAIL, "error message is not displayed or displayed wrong error message");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

		} catch (Exception e) {
			sa.fail("Context :" + e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 33)
	public void TC_Chemia_5_1_Validate_Removeing_step_From_Manfacturing_method() {

		SoftAssert sa = new SoftAssert();
		try {
			Thread.sleep(1000);
			manfacturingmethodspage.CheckStepNamecheckboxonpoup(3);
			manfacturingmethodspage.ClickOnRemoveStepButton();
			manfacturingmethodspage.ClickYesRemoveButton();
			Thread.sleep(500);
			nodecreation("Removeing Step method", "Step(s) has been removed", "success Message dispalyed proparly",
					"Error message is not displayed (or) displayed erong error message");

		} catch (Exception e) {
			sa.fail("Context :" + e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 34, dependsOnMethods = "TC_Chemia_5_1_Validate_Creating_Manfacturing_Method")
	public void TC_Chemic_5_1_Validate_disable_And_Enable_Manfacturing_Method() {

		SoftAssert sa = new SoftAssert();
		String Form_Type = FormTypes[0] + "Dosage Form" + dkey;
		String Method_Name = MethodName[0] + dkey;

		int i, j = 0;
		try {
			Eutil.refresh();
			manfacturingmethodspage.SelectDosageFormOnpage(Form_Type);
			for (i = 0; i <= MethodName.length - 1; i++) {
				j = i + 1;
				String mname = manfacturingmethodspage.GetMethodNamecolumn(j);
				if (mname.equals(Method_Name)) {
					System.out.println(Method_Name + "Method name is displaying: " + mname);
					break;
				}
			}
			manfacturingmethodspage.clickonDisbaleButton(j);
			Thread.sleep(1000);
			manfacturingmethodspage.ClickYesDisableButton();
			Thread.sleep(1000);
			nodecreation("Disabling a method", "has been disabled", "success Message dispalyed proparly",
					"Error message is not displayed (or) displayed erong error message");

			Thread.sleep(2000);
			manfacturingmethodspage.clickonEnableButton(j);
			Thread.sleep(500);
			nodecreation("Enabling the method", "has been enabled", "success Message dispalyed proparly",
					"Error message is not displayed (or) displayed erong error message");

		} catch (Exception e) {
			sa.fail("Context :" + e.getMessage());
			e.printStackTrace();
		} finally {
			sa.assertAll();
		}

	}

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
 */
