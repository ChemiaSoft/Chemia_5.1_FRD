package com.chemia.formulation.testcases;

import java.util.Map;

import org.postgresql.translation.messages_bg;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.chemia.formulation.base.BaseTest;
import com.chemia.formulation.pages.NoteBookPages;
import com.chemia.formulation.utils.ExcelUtilitys;

public class ExperimentE2ETestCases extends BaseTest {

	private String dkey = Extentreport.getTodaysDateTime();
	private String SolidDosageForm, LiquidDosageForm, SemiSolidDosageForm, ProjetCode, NoteBookName, MFGMethod,
			ExperimentCode, Password;
	private String[] APIMaterialCode = { "API(MaterialCode-1)", "API(MaterialCode-2)", "API(MaterialCode-3)" };
	private String[] API = { "API(Material)-1", "API(Material)-2", "API(Material)-3" };
	private String[] ExipientMaterialCode = { "EXP(MaterialCode-1)", "EXP(MaterialCode-2)", "EXP(MaterialCode-3)" };
	private String[] Exipient = { "EXP(Material)-1", "EXP(Material)-2", "EXP(Material)-3" };
	private String[] Source = { "Source-1", "Source-2", "Source-3" };
	private String[] TechnicalGrade = { "TechnicalGrade-1", "TechnicalGrage-2" };
	private String[] BatchNumber = { "BTnumber-1", "BTnumber-2", "BTnumber-3" };
	private String[] Stage = { "Stage-1", "Stage-2", "Stage-3" };

	private String Pre_TL = null;

	private Map<String, Object> data;

	private ExperimentE2ETestCases() throws Exception {

		ExcelUtils = new ExcelUtilitys();
		data = ExcelUtils.prepareRowData(cons.FRDTestData_File, "ExperimentData", 0);

	}

	public void OpenExperiment(String ExpCode) throws Exception {

		notebook.SearchExperimentCode(ExpCode);

	}

	@Test(priority = -1)
	public void Settings() {

		SoftAssert sa = new SoftAssert();
		try {
			login("qa");
			leftmenu.NavigateToFDSettingspage();
			// All the settings
			qasettingspage.UnCheckUploadFileAuthCheckBox();
			qasettingspage.SelectEnableFormulaApprovalRadioButton();
			qasettingspage.UnCheckincludeActivityTimeCheckBox();
			qasettingspage.CheckIncludeVerificationCheckBox();
			qasettingspage.CheckSaveExpRemarksCheckBox();
			qasettingspage.SelectExpBatchNumberSetting(4);
			// All the settings
			qasettingspage.ClickSaveSettingsButton();
			qasettingspage.EnterComments("Modifying the settings");
			qasettingspage.ClickYesButtonOnCommentsPopup();

			logout();

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 0)
	public void TC_Chemia_5_1_Validate_Creating_Experiment() {

		SoftAssert sa = new SoftAssert();
		this.ProjetCode = (String) data.get("ProjectCode");
		this.NoteBookName = (String) data.get("NoteBookName");
		this.SolidDosageForm = (String) data.get("SolidDosageForm");

		try {
			this.Password = getDataFromProparties("password");
			login("s1");
			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			Thread.sleep(3000);
			notebook.CreateExperiment(SolidDosageForm, "1000", "units");
			Thread.sleep(1000);
			String message = landingdashboardpage.GetTostMessage2();
			ExtentTest PR = Extentreport.test.get().createNode("Creating An experiment");
			if (message.contains("added to notebook")) {
				PR.log(Status.PASS, "Experiment is created with experiment code " + message.split(" ")[1]);
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				this.ExperimentCode = notebook.GetExperimentCode();
				if (ExperimentCode.equals(message.split(" ")[1])) {
					PR.log(Status.PASS, "Created experiment is displaying in the Experiment list");
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}
			} else {
				PR.log(Status.FAIL, "Experiment is not created with experiment code");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 1)
	public void TC_Chemia_5_1_Validate_Summary_And_Formulation_proparties() {

		SoftAssert sa = new SoftAssert();
		try {
			/*
			 * login("s1"); landingdashboardpage.NavigateToProject("APC");
			 * projectpage.Navigatetonotebook("ATNB-1");
			 * notebook.NavigateToExperimentEditor("APC/FD000039/005");
			 */
			notebook.NavigateToExperimentEditor(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(3000);

			ExtentTest PR = Extentreport.test.get().createNode("Summary Section");

			// Summary Section
			experimenteditorpage.EnterUnitWeight("1000");
			experimenteditorpage.SelectMFGMethod();
			Thread.sleep(1000);
			experimenteditorpage.SelectROA();
			experimenteditorpage.EnterAimFeild("Modified the Aim Feild for testing purpose");
			PR.log(Status.PASS,
					"Added the unit weight, slected the MFG method & Selected the ROA then modified the AIM");
			PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			// Formulation Proparties

			ExtentTest PR2 = Extentreport.test.get().createNode("Formulation proparties section");

			experimenteditorpage.ClickAddFormulationPropButton();
			experimenteditorpage.EnterProartieName("Formulation Propartie-1", 1);
			experimenteditorpage.EnterProartieValue("Added for testing purpose", 1);
			experimenteditorpage.ClickSaveFormulationPropButton();

			experimenteditorpage.ClickAddFormulationPropButton();
			experimenteditorpage.EnterProartieName("Formulation Propartie-2", 2);
			experimenteditorpage.EnterProartieValue("Added for testing purpose", 2);
			experimenteditorpage.ClickSaveFormulationPropButton();

			PR2.log(Status.PASS, "Added the formulation propartie to the experiment");
			PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			experimenteditorpage.SelectFormulationProparite(1);
			experimenteditorpage.ClickEditFormulationPropButton();
			experimenteditorpage.EnterProartieValue("Modified for testing purpose", 1);
			experimenteditorpage.ClickSaveFormulationPropButton();

			PR2.log(Status.PASS, "Modified the formulation propartie");
			PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			experimenteditorpage.SelectFormulationProparite(2);
			experimenteditorpage.ClickRemoveFormulationPropButton();
			experimenteditorpage.ClickYesRemovePropartieButton();
			PR2.log(Status.PASS, "Removed the formulation propartie");
			PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 2)
	public void TC_Chemia_5_1_Validate_API_And_Stage_Sections() {

		SoftAssert sa = new SoftAssert();
		try {
			/*
			 * login("s1"); landingdashboardpage.NavigateToProject("APC");
			 * projectpage.Navigatetonotebook("ATNB-1");
			 * notebook.NavigateToExperimentEditor("APC/FD000039/005");
			 */

			// API Details secteion
			Thread.sleep(1000);
			experimenteditorpage.ClickAddAPIButtonInAPIDetails();
			experimenteditorpage.EnterAPIMaterialCodeInAddAPIPopup(APIMaterialCode[0]);
			experimenteditorpage.EnterAPISaltnameInAddAPIPopup(API[0]);
			experimenteditorpage.EnterSaltMolWeightInAddAPIPopup("236.63");
			experimenteditorpage.SelectBaseSameAsSaltCheckBoxInAddAPIPopup();
			experimenteditorpage.ClickSaveAPIButtonOnAddAPIDetailsPopup();
			landingdashboardpage.CloseTostMessage();

			Thread.sleep(1000);

			experimenteditorpage.ClickAddAPIButtonInAPIDetails();
			experimenteditorpage.EnterAPIMaterialCodeInAddAPIPopup(APIMaterialCode[1]);
			experimenteditorpage.EnterAPISaltnameInAddAPIPopup(API[1]);
			experimenteditorpage.EnterSaltMolWeightInAddAPIPopup("236.63");
			experimenteditorpage.SelectBaseSameAsSaltCheckBoxInAddAPIPopup();
			experimenteditorpage.ClickSaveAPIButtonOnAddAPIDetailsPopup();
			nodecreation2("Adding the API in API details section", "saved successfully",
					"Api Details are added & displaying in the list",
					"Error message is not displayed (or) Displayed the wrong error message");
			landingdashboardpage.CloseTostMessage();

			Thread.sleep(1000);
			experimenteditorpage.ClickOnAPICodeONAPIdetailsSection(API[0]);
			experimenteditorpage.EnterSaltMolWeightInAddAPIPopup("256.369");
			experimenteditorpage.ClickSaveAPIButtonOnEditAPIDetailsPopup();
			nodecreation2("Modifying the API in API details section", "saved successfully",
					"Api Details are Modified & displaying in the list",
					"Error message is not displayed (or) Displayed the wrong error message");
			landingdashboardpage.CloseTostMessage();

			Thread.sleep(1000);
			experimenteditorpage.CheckAPICheckBox(API[1]);
			experimenteditorpage.ClickRemoveAPIButton();
			experimenteditorpage.ClickYesRemoveAPIButton();
			nodecreation2("Removeing the API in API details section", "removed successfully",
					"Api Details are removed & removed from the list",
					"Error message is not displayed (or) Displayed the wrong error message");
			landingdashboardpage.CloseTostMessage();

			// Stage Details section
			Thread.sleep(1000);
			experimenteditorpage.ClickAddstageButton();
			experimenteditorpage.EnterStageName(Stage[0]);
			experimenteditorpage.EnterBatchSize(1000);
			experimenteditorpage.ClickSavestageButton();
			nodecreation2("Adding Stage-1 to the experiment", "saved successfully",
					"Stage Details are added & displaying in the list",
					"Error message is not displayed (or) Displayed the wrong error message");

			Thread.sleep(1000);
			experimenteditorpage.ClickAddstageButton();
			experimenteditorpage.EnterStageName(Stage[1]);
			experimenteditorpage.EnterBatchSize(900);
			experimenteditorpage.ClickSavestageButton();
			nodecreation2("Adding Stage-2 to the experiment", "saved successfully",
					"Stage Details are added & displaying in the list",
					"Error message is not displayed (or) Displayed the wrong error message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

//	@Test(priority = 3)
	public void TC_Chemia_5_1_Validate_ManfacturingFormula_DespensingDeteial_Section() {

		SoftAssert sa = new SoftAssert();
		try {
			// Manfacturing formula Section

			// Adding API
			experimenteditorpage.ClickAddAPIButtonInMFGFormula();
			experimenteditorpage.SelecStageInAddAPIpopup(Stage[0]);
			experimenteditorpage.SelecAPIInAddAPIpopup(API[0]);
			experimenteditorpage.EnterStrengthInAddAPIPopup(200);
			experimenteditorpage.SelectStrengthUOMINAddAPIPopup("mg");
			experimenteditorpage.EnterSpecificationInAddAPIPopup("API Specification");
			experimenteditorpage.ClickSaveAPIButtonInAddAPIPopup();

			ExtentTest PR = Extentreport.test.get().createNode("Adding API to the Manfacturing formula section");
			boolean apiDisplayed = experimenteditorpage.GetMaterialNameInManfacturingFormulaSection(API[0]);
			if (apiDisplayed) {
				PR.log(Status.PASS, "Added API is displaying Manfacturing formula section");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR.log(Status.FAIL, "API is not addd to manfacturing formula section");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			Thread.sleep(1000);

			// Adding Exipient
			experimenteditorpage.ClickAddExipientInMFGFormula();
			experimenteditorpage.SelectStageInAddExipientPopup(Stage[2]);

			// Technical grade
			experimenteditorpage.EnterMaterialCodeInAddExipientPopup(ExipientMaterialCode[0]);
			experimenteditorpage.EnterIngredientNamedAddExipientPopup(Exipient[0]);
			experimenteditorpage.EnterFunctionInAddExipientPopup("Filler");
			experimenteditorpage.EnterSpecificationdAddExipientPopup("Exipient Specicification");
			experimenteditorpage.EnterTHValueInAddExipientPopup(200);
			experimenteditorpage.SelectUOMOnAddExipirntPopup("mg");
			Thread.sleep(1000);
			experimenteditorpage.ClickSaveExipientButton();

			ExtentTest PR2 = Extentreport.test.get().createNode("Adding Execpient to the Manfacturing formula section");
			boolean EXPDisplayed = experimenteditorpage.GetMaterialNameInManfacturingFormulaSection(Exipient[0]);
			if (EXPDisplayed) {
				PR2.log(Status.PASS, "Added Exipient is displaying Manfacturing formula section");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR2.log(Status.FAIL, "Exipient is not addd to manfacturing formula section");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			// Modifying Exipient.
			experimenteditorpage.ClickSettingIconForMatertialInMFGFormulaSection(Exipient[0]);
			experimenteditorpage.ClickEditMaterialbutton();
			experimenteditorpage.EnterTHValueInAddExipientPopup(150);
			experimenteditorpage.ClickSaveExipientButton();

			ExtentTest PR3 = Extentreport.test.get().createNode("Modifying the exipient details");
			String Thqty = experimenteditorpage.GetThQuntityInManfacturingFormulaSection(Exipient[0]);
			if (Thqty.contains("150")) {
				PR3.log(Status.PASS, "Exipient is modified & Materail is updated");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR3.log(Status.FAIL, "Exipient is not updated");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			// Despensing Details section

			// API Dispensing Details
			experimenteditorpage.ClickSettingIconInDespensingDetailsSection(API[0]);
			experimenteditorpage.ClickAddBatchDetailsButton();
			
			//experimenteditorpage.EnterTechnicalGreadeinAddAPIBatchDetailsPopup(TechnicalGrade[0]);
			experimenteditorpage.EnterSourceInAddAPIBatchDetailsPopup(Source[0]);
			experimenteditorpage.EnterBatchNumberInAddAPIBatchDetailsPopup(BatchNumber[1]);
			experimenteditorpage.ClickPotenceyCorrectionButton();
			experimenteditorpage.EnterAssayValue("99.52");
			experimenteditorpage.EnterLODValue("0.23");
			experimenteditorpage.ClickCaluclatePCvalueButton();

			String PCvalue = experimenteditorpage.GetCalculatedPCvalue();
			ExtentTest PR4 = Extentreport.test.get().createNode("Calculating the PC value for API materail");
			if (PCvalue != null) {
				PR4.log(Status.PASS, "Potency correction value is calculated for API materail");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR4.log(Status.FAIL, "PC value is not calculated");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			experimenteditorpage.ClickSavePotencyButton();

			String ReqQTYValue = experimenteditorpage.GetReqQTY();

			if (ReqQTYValue != null) {
				PR4.log(Status.PASS, "Requried Quantity is calculated");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR4.log(Status.FAIL, "Requried Quantity is not calculated");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			experimenteditorpage.EnterAvailableQTYValueInAddAPIBatchDeatils("1000");
			experimenteditorpage.ClickSaveBatchDeatialsButton();

			String tobedisp = experimenteditorpage.GetTobeDispensedQTY(API[0]);

			if (tobedisp != null) {
				PR4.log(Status.PASS, "Tobedispensed QTY is calculated for the API material");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR4.log(Status.FAIL, "To be dispensed QTY is not calculated");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			// Exipient Dispensing Details

			experimenteditorpage.ClickSettingIconInDespensingDetailsSection(Exipient[0]);
			experimenteditorpage.ClickAddBatchDetailsButton();
			experimenteditorpage.EnterTechnicalGreadeinAddEXPBatchDetailsPopup(TechnicalGrade[0]);
			experimenteditorpage.EnterSourceInAddAPIBatchDetailsPopup(Source[0]);
			experimenteditorpage.EnterBatchNumber(BatchNumber[0]);
			experimenteditorpage.EnterAvailableQTYInAddEXPBatchDetailsPopup("1000");
			experimenteditorpage.ClickSaveBatchDeatialsButton();

			String Expitobedisp = experimenteditorpage.GetTobeDispensedQTY(Exipient[0]);
			ExtentTest PR5 = Extentreport.test.get().createNode("Adding Batch details of exipient materail");
			if (Expitobedisp != null) {
				PR5.log(Status.PASS, "Exipient Batch Details are added to despensing details section");
				PR5.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR5.log(Status.FAIL, "PC value is not calculated");
				PR5.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 4)
	public void TC_Chemia_5_1_Validate_Manfacturing_Procedure_Section() {

		SoftAssert sa = new SoftAssert();
		String InseartStep = "Insearted Step";
		try {
			/*
			 * login("s1"); landingdashboardpage.NavigateToProject("APC");
			 * projectpage.Navigatetonotebook("ATNB-1");
			 * notebook.NavigateToExperimentEditor("APC/FD000039/005");
			 * experimenteditorpage.SelectMFGMethod(); Thread.sleep(1000);
			 */
			experimenteditorpage.clickOnStepsettingIcon(1);
			experimenteditorpage.clickEditStepButton();
			Thread.sleep(3000);
			experimenteditorpage.EnterStepProcedure(" Step Procedure is added for testing purpose");
			experimenteditorpage.ClickSaveStepButtoninEditStepPopup();
			Thread.sleep(500);
			nodecreation2("Adding procedure to the step", "Step Edited successfully.",
					"Step edited successfully & displayed the success message",
					"Step Is not edited (or) message is not displayed");

			Thread.sleep(1000);
			experimenteditorpage.clickOnStepsettingIcon(1);
			experimenteditorpage.clickEditObservationButton();
			Thread.sleep(3000);
			experimenteditorpage.EnterStepObservation("Observation is edited for testing purpose");
			experimenteditorpage.ClickSaveObservationButtonInEditObservationPopup();
			String Updated1 = experimenteditorpage.GetStepUpdatedB(1);
			ExtentTest PR1 = Extentreport.test.get().createNode("Adding observation to the step");
			if (Updated1 != null) {
				PR1.log(Status.PASS, "Observation is added to the step & Updated by is displayed on the step");
				PR1.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR1.log(Status.FAIL, "Observation is not added to the step");
				PR1.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			Thread.sleep(1000);
			experimenteditorpage.ClickAddStepButton();
			experimenteditorpage.EnterStepNameInEditStepPopup("New Step-2");
			experimenteditorpage.EnterStepProcedure("procedure is added while creating the step");
			experimenteditorpage.ClickSaveStepButtoninEditStepPopup();
			Thread.sleep(500);
			nodecreation2("Adding Step to the Procedure", "Step added successfully",
					"Step added successfully & displayed the success message",
					"Step Is not added (or) message is not displayed");

			Thread.sleep(1000);
			experimenteditorpage.clickOnStepsettingIcon(2);
			experimenteditorpage.clickEditObservationButton();
			Thread.sleep(3000);
			experimenteditorpage.EnterStepObservation("Observation is Added to the Added step");
			experimenteditorpage.ClickSaveObservationButtonInEditObservationPopup();
			String Updated2 = experimenteditorpage.GetStepUpdatedB(2);
			ExtentTest PR2 = Extentreport.test.get().createNode("Adding observation to the added step");
			if (Updated2 != null) {
				PR2.log(Status.PASS, "Observation is added to the step");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR2.log(Status.FAIL, "Observation is not added to the step");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			Thread.sleep(1000);
			experimenteditorpage.clickOnStepsettingIcon(2);
			experimenteditorpage.clickInsertStepButton();
			experimenteditorpage.EnterStepNameInEditStepPopup(InseartStep);
			experimenteditorpage.EnterStepProcedure("Inseart step procedure is added for testing purpose");
			experimenteditorpage.ClickSaveStepButtoninInseartStepPopup();
			Thread.sleep(500);
			String Mess = landingdashboardpage.GetTostMessage2();
			String InsStep = experimenteditorpage.GetStep(2, InseartStep);
			ExtentTest PR3 = Extentreport.test.get().createNode("Inseart Step to procedure");
			if (Mess.contains("Step added successfully")) {
				PR3.log(Status.PASS, "Step is insearted to the ");
				if (InsStep.contains(InseartStep)) {
					PR3.log(Status.PASS, "Insearted Step is displaying in the procedure");
					PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
				}

			} else {
				PR3.log(Status.FAIL, "Step is not insearted to the procedure");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}

			Thread.sleep(1000);
			experimenteditorpage.clickOnStepsettingIcon(2);
			experimenteditorpage.ClickRemoveStepButtonOnStep();
			experimenteditorpage.ClickYesRemoveStepbutton();
			Thread.sleep(500);
			nodecreation("Removeing Step from procedure", "Step has been removed successfully",
					"Step is removed & displayed Success message", "Step is not removed (or) Displayed wrong message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 5)
	public void TC_Chemia_5_1_Validate_Attachemnt_Section() {

		SoftAssert sa = new SoftAssert();

		try {
			/*
			 * login("s1"); landingdashboardpage.NavigateToProject("APC");
			 * projectpage.Navigatetonotebook("ATNB-1");
			 * notebook.NavigateToExperimentEditor("APC/FD000039/005");
			 */

			Thread.sleep(1000);
			experimenteditorpage.ClickUploadAttchemntbutton();
			experimenteditorpage.UploadFileToAttachemnt(cons.Upload_PDF_File);
			Thread.sleep(1000);
			experimenteditorpage.EnterAttachmentName("Attachment-1");
			experimenteditorpage.ClickSaveAttchemntbutton();
			nodecreation2("Adding Attachemnt to the Experiment", "Attachment's successfully uploaded",
					"attachemnt is uploadded & message displayed ",
					"Message is not displayed (or) wrong error message is displayed");

//			experimenteditorpage.ClickUploadAttchemntbutton();
//			experimenteditorpage.UploadFileToAttachemnt(cons.Upload_Imeage_File);
//			Thread.sleep(1000);
//			experimenteditorpage.EnterAttachmentName("Attachment-2");
//			experimenteditorpage.ClickSaveAttchemntbutton();

//			Thread.sleep(2000);
//			experimenteditorpage.ClickEditAttachemntButton(1);
//			experimenteditorpage.EnterAttachmentDescription("Description is added for testing purpose");
//			experimenteditorpage.ClickSaveAttchemntbutton();
//			nodecreation2("Editing Attachemnt to the Experiment", "Updated successfully",
//					"attachemnt is Modified & message displayed ",
//					"Message is not displayed (or) wrong error message is displayed");

//			Thread.sleep(2000);
//			experimenteditorpage.ClickRemoveAttachemntButton(2);
//			experimenteditorpage.ClickYesRemoveAttachemntButton();
//			nodecreation2("Removeing Attachemnt to the Experiment", "Attachment Removed",
//					"attachemnt is Removed & message displayed ",
//					"Message is not displayed (or) wrong error message is displayed");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 6)
	public void TC_Chemia_5_1_Validate_ResultParameter_Section() {

		SoftAssert sa = new SoftAssert();

		try {

			Thread.sleep(1000);
			experimenteditorpage.ClickAddQuntutativeParameterButton();
			experimenteditorpage.EnterParameterCode(1, "PR1");
			experimenteditorpage.EnterParameterName(1, "Parameter-1");
			experimenteditorpage.SelectInputOrOutPut(1, "input");
			experimenteditorpage.SelectUserEnterdOrFormula(1, "user");
			experimenteditorpage.SelectType(1, "Text");
			experimenteditorpage.EnterTextValue(1, "Text value");
			experimenteditorpage.SelectUOM(1);
			experimenteditorpage.EnterParameterRemarks(1, "Remarks are added");
			experimenteditorpage.ClickSaveQuntutativeParameterButton();
			nodecreation2("Adding qunatitive result parameter", "Parameter saved successfully",
					"Parameter is added & message displayed ",
					"Message is not displayed (or) wrong error message is displayed");

//			Thread.sleep(1000);
//			experimenteditorpage.SelectParameterCheckBox(1);
//			experimenteditorpage.ClickEditQuntutativeParameterButton();
//			experimenteditorpage.EnterParameterRemarks(1, "Remarks are added");
//			experimenteditorpage.ClickSaveQuntutativeParameterButton();
//			nodecreation2("Modifying qunatitive result parameter", "Parameter saved successfully",
//					"Parameter is edited & message displayed ",
//					"Message is not displayed (or) wrong error message is displayed");

//			Thread.sleep(1000);
//			experimenteditorpage.SelectParameterCheckBox(1);
//			experimenteditorpage.ClickRemoveQuntutativeParameterButton();
//			experimenteditorpage.ClickYesRemoveParameterButton();
//			nodecreation2("Removeing qunatitive result parameter", "Parameter removed successfully",
//					"Parameter is Removed & message displayed ",
//					"Message is not displayed (or) wrong error message is displayed");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 7)
	public void TC_Chemia_5_1_Validate_Saving_experiment() {

		SoftAssert sa = new SoftAssert();

		try {
			ExtentTest PR = Extentreport.test.get().createNode("Saving the Experiment");
			Thread.sleep(1000);

			experimenteditorpage.ClickSaveExperiemntButton();
			experimenteditorpage.EnterSaveExperimetnComments("Saving the experiment");
			PR.log(Status.INFO, "Comments Popup is displayed & enterd the comments");
			experimenteditorpage.ClickSaveExperimentcommentsSaveButton();
			Thread.sleep(1000);
			landingdashboardpage.waitForLoaderRemoval();
			String mess = successmessagepage.getSuccessMessage();

			if (mess.contains("saved successfully")) {
				PR.log(Status.PASS, "Experiemnt is saved & navigatded to Success page");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR.log(Status.FAIL, "Experiment is not saved (or) not navigated to successpage");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 8)
	public void TC_Chemia_5_1_Validate_PreApprovalRework_and_preApprove_experiment() {

		SoftAssert sa = new SoftAssert();

		try {
			Pre_TL = "Mr. " + getDataFromProparties("TLFN") + " " + getDataFromProparties("TLLN");

			ExtentTest PR = Extentreport.test.get().createNode("Submitting The experiment for  pre-approval");

			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			notebook.NavigateToExperimentEditor(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(3000);

			experimenteditorpage.ClickPreApproveExperimentButton();
			experimenteditorpage.SelectPreApproveUser(Pre_TL);
			experimenteditorpage.EnterExperimetnPreApprovalSubmitComments("Submitting for Pre-Approval");
			experimenteditorpage.ClickPreApproveConfrimButton();
			Thread.sleep(500);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(2000);
			String mess = successmessagepage.getSuccessMessage();
			if (mess.contains("pre approval successfully")) {
				PR.log(Status.PASS, "Experiemnt is submitted for Pre-approval & Navigated to success message page");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR.log(Status.FAIL, "Experiment is not submitted for Pre-approval");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			successmessagepage.ClickNoteBookLink();
			Thread.sleep(500);
			landingdashboardpage.waitForLoaderRemoval();
			String status2 = notebook.getExperimentStatus(ExperimentCode);

			if (status2.equals("PRE-APPROVAL REQUESTED")) {
				PR.log(Status.PASS, "Experiment Status is chenged to pre-approval rework");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR.log(Status.FAIL, "not changed the status");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			logout();
			login("tl");
			ExtentTest PR2 = Extentreport.test.get().createNode("Submitting The experiment for  pre-approval rework");
			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			notebook.NavigateToExperimentViewer(ExperimentCode);
			Thread.sleep(1000);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(2000);
			experimenteditorpage.ClickPreApprovalReworkButton();
			experimenteditorpage.EnterPreApprovalReworkComments("Rework on the formula");
			experimenteditorpage.EnterPassword(Password);
			experimenteditorpage.ClickPreApprovalConfrimReworkButton();
			Thread.sleep(1000);
			String mess2 = landingdashboardpage.GetTostMessage2();

			if (mess2.contains("Pre-Approval Rework")) {
				PR2.log(Status.PASS, "Experiment is submitted for pre-approval rework & displayed the message");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR2.log(Status.FAIL, "experiment is not submitted for pre-approval rework");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			logout();
			login("s1");
			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			String status = notebook.getExperimentStatus(ExperimentCode);

			if (status.equals("PRE-APPROVAL REWORK")) {
				PR2.log(Status.PASS, "Experiment Status is chenged to pre-approval rework");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR2.log(Status.FAIL, "not changed the status");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			notebook.NavigateToExperimentEditor(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(2000);
			ExtentTest PR3 = Extentreport.test.get()
					.createNode("Submitting The experiment for  pre-approval after rework");
			experimenteditorpage.ClickPreApproveExperimentButton();
			experimenteditorpage.SelectPreApproveUser(Pre_TL);
			experimenteditorpage.EnterExperimetnPreApprovalSubmitComments("Submitting for Pre-Approval after rework");
			experimenteditorpage.ClickPreApproveConfrimButton();
			Thread.sleep(1000);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(2000);
			String mess3 = successmessagepage.getSuccessMessage();

			if (mess3.contains("pre approval successfully")) {
				PR3.log(Status.PASS,
						"Experiemnt is submitted for Pre-approval after rework & Navigated to success message page");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR3.log(Status.FAIL, "Experiment is not submitted for Pre-approval after rework");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			logout();
			login("tl");
			ExtentTest PR4 = Extentreport.test.get().createNode("Pre-approveing the Experiment");
			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			notebook.NavigateToExperimentViewer(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(2000);
			experimenteditorpage.ClickPreApprovalApproveButton();
			experimenteditorpage.EnterPassword(Password);
			experimenteditorpage.ClickPreApprovalConfrimApproveButton();

			String mess4 = landingdashboardpage.GetTostMessage2();

			if (mess4.contains("Experiment Pre-Approved Successfully")) {
				PR4.log(Status.PASS, "Experiment is pre-approved & displayed the message");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR4.log(Status.FAIL, "experiment is not pre-approved");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			Thread.sleep(2000);
			String status3 = notebook.getExperimentStatus(ExperimentCode);

			if (status3.equals("PRE-APPROVED")) {
				PR4.log(Status.PASS, "Experiment Status is chenged to PRE-APPROVED");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR4.log(Status.FAIL, "not changed the status");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}
			logout();
		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 9)
	public void TC_Chemia_5_1_Validate_Verification_And_VerificationRework_Experiment() {

		SoftAssert sa = new SoftAssert();

		try {

			login("s1");
			ExtentTest PR = Extentreport.test.get().createNode("Submitting experiment for Verification");

			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			notebook.NavigateToExperimentEditor(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(1000);
			experimenteditorpage.ClickSubmitForVerificationButton();
			try {
				experimenteditorpage.ClickYesButtonOnAlertPopup();
			} catch (Exception e) {
				System.out.println("Aleart Popup is not displayed");
			}
			experimenteditorpage.SelectVerificationUser(Pre_TL);
			experimenteditorpage
					.EnterExperimetnSubmitVerificationComments("Submitting the experiment for verification");
			experimenteditorpage.EnterPassword(Password);
			experimenteditorpage.ClickOnConfrimSubmitVerification();
			Thread.sleep(500);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(1000);
			String mess = successmessagepage.getSuccessMessage();

			if (mess.contains("submitted for review")) {
				PR.log(Status.PASS, "Experiemnt is submitted Verification & Navigated to success message page");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR.log(Status.FAIL, "Experiment is not submitted for Verification");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			successmessagepage.ClickNoteBookLink();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(1000);
			String status = notebook.getExperimentStatus(ExperimentCode);

			if (status.equals("VERIFICATION REQUESTED")) {
				PR.log(Status.PASS, "Experiment Status is changed to Verification requested");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR.log(Status.FAIL, "not changed the status");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			ExtentTest PR2 = Extentreport.test.get().createNode("Submitting experiment Verification Rework");

			logout();
			login("tl");

			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			notebook.NavigateToExperimentViewer(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(2000);
			experimenteditorpage.ClickProcedureCommetsButton();
			experimenteditorpage
					.EnterCommentsForProcedureSection("Comments are added to proccedure section for testing purpose");
			PR2.log(Status.INFO, "Added comments for the Section");
			PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			experimenteditorpage.ClickAddProcedureButton();

			Thread.sleep(1000);

			experimenteditorpage.ClickOnSuggestImprovementbutton();
			Thread.sleep(2000);
			experimenteditorpage
					.EnterExperimetnVerificationreworkComments("Experiment is submitted for verification rework");
			Thread.sleep(500);
			experimenteditorpage.EnterPassword(Password);
			experimenteditorpage.ClickOnConfrimSuggestImprovementbutton();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(1000);
			String mess2 = successmessagepage.getSuccessMessage();

			if (mess2.contains("rework with review")) {
				PR2.log(Status.PASS, "Experiemnt is submitted Verification Rework & Navigated to success message page");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR2.log(Status.FAIL, "Experiment is not submitted for Verification rework");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			successmessagepage.ClickNoteBookLink();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(1000);
			String status2 = notebook.getExperimentStatus(ExperimentCode);

			if (status2.contains("VERIFICATION REWORK")) {
				PR2.log(Status.PASS, "Experiment Status is changed to Verification Rework");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR2.log(Status.FAIL, "not changed the status");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			logout();
			login("s1");

			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			notebook.NavigateToExperimentEditor(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(3000);

			experimenteditorpage.ClickProcedureCommetsButton();
			Thread.sleep(2000);
			if (experimenteditorpage.GetCommentsFormProcedureSection() != null) {

				PR2.log(Status.PASS, "Added comments are displaying");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			} else {
				PR2.log(Status.FAIL, "Comments are not displaying in the popup");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			experimenteditorpage.ClickCancelButton();

			ExtentTest PR3 = Extentreport.test.get().createNode("Submitting experiment Verification after Rework");

			experimenteditorpage.ClickSubmitForVerificationButton();
			try {
				experimenteditorpage.ClickYesButtonOnAlertPopup();
			} catch (Exception e) {
				System.out.println("Aleart Popup is not displayed");
			}
			experimenteditorpage.SelectVerificationUser(Pre_TL);
			experimenteditorpage.EnterExperimetnSubmitVerificationComments(
					"Submitting the experiment for verification after rework");
			experimenteditorpage.EnterPassword(Password);
			experimenteditorpage.ClickOnConfrimSubmitVerification();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(1000);
			String mess3 = successmessagepage.getSuccessMessage();
			if (mess3.contains("submitted for review")) {
				PR3.log(Status.PASS,
						"Experiemnt is submitted Verification after rework & Navigated to success message page");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR3.log(Status.FAIL, "Experiment is not submitted for Verification after rework");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			successmessagepage.ClickNoteBookLink();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(1000);
			String status3 = notebook.getExperimentStatus(ExperimentCode);

			if (status3.equals("VERIFICATION REQUESTED")) {
				PR3.log(Status.PASS, "Experiment Status is changed to Verification requested");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR3.log(Status.FAIL, "not changed the status");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			logout();
			login("tl");

			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			notebook.NavigateToExperimentViewer(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(1000);
			ExtentTest PR4 = Extentreport.test.get().createNode("Verifying the experiment");

			experimenteditorpage.ClickProcedurePriviousCommetsButton();

			Thread.sleep(2000);
			if (experimenteditorpage.GetProcedurePreviousComments() != null) {
				PR4.log(Status.PASS, "Previously added comments are displaying for the section");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			} else {
				PR4.log(Status.FAIL, "Comments are not displaying in the popup");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}
			experimenteditorpage.ClickCancelButton();

			experimenteditorpage.ClickOnVerifyExperimentButton();
			Thread.sleep(1000);
			experimenteditorpage.EnterPassword(Password);
			experimenteditorpage.ClickOnConfrimVerificationbutton();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(1000);

			String mess4 = successmessagepage.getSuccessMessage();
			if (mess4.contains("verified successfully")) {
				PR4.log(Status.PASS, "Experiemnt is Verified & Navigated to success message page");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR4.log(Status.FAIL, "Experiment is not Verified after rework");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			successmessagepage.ClickNoteBookLink();
			landingdashboardpage.waitForLoaderRemoval();

			String status4 = notebook.getExperimentStatus(ExperimentCode);

			if (status4.equals("VERIFIED")) {
				PR4.log(Status.PASS, "Experiment Status is changed to Verified");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR4.log(Status.FAIL, "not changed the status");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}
			logout();

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 10)
	public void TC_Chemia_5_1_Validate_Disscussion_Conclusion_and_FurtherActions_Section() {

		SoftAssert sa = new SoftAssert();

		try {
			login("s1");
			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			notebook.NavigateToExperimentEditor(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(3000);
			experimenteditorpage.EnterDisscussions("Disscussion are added for testing purpose");
			experimenteditorpage.EnterConclusion("Conclusion is added for testing purpose");
			ExtentTest PR = Extentreport.test.get().createNode("Adding Disscussion & Conclusion to the experiment");
			PR.log(Status.PASS, "Disscussion & remarks are added to the expeiment");
			PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			experimenteditorpage.ClickAddFurtheracetionButton();
			experimenteditorpage.EnterFurtherActions("Further actions are added for testing purpose");
			experimenteditorpage.ClickSaveFurtherActionButton();

			ExtentTest PR2 = Extentreport.test.get().createNode("Adding Further actions");

			if (experimenteditorpage.FurtherActionCreated()) {

				PR.log(Status.PASS, "Further Action is added to the experiment");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR.log(Status.FAIL, "Further action is not added");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			}
			Thread.sleep(1000);

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 11)
	public void TC_Chemia_5_1_Validate_Review_And_ReviewRework_Experiment() {

		SoftAssert sa = new SoftAssert();

		try {

			ExtentTest PR = Extentreport.test.get().createNode("Submitting experiment for Approval");

			experimenteditorpage.ClickOnSubmitForReviewButtonbutton();
			try {
				experimenteditorpage.ClickYesButtonOnAlertPopup();
			} catch (Exception e) {
				System.out.println("Aleart Popup is not displayed");
			}
			experimenteditorpage.SelectReviewerUser(Pre_TL);
			experimenteditorpage.EnterExperimetnSubmitReviewComments("Submitting the experiment for Approval");
			experimenteditorpage.EnterPassword(Password);
			experimenteditorpage.ClickOnConfrimSubmitReviewbutton();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(10000);
			String mess = successmessagepage.getSuccessMessage();

			if (mess.contains("submitted for review successfully")) {
				PR.log(Status.PASS, "Experiemnt is submitted for approval & Navigated to success message page");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR.log(Status.FAIL, "Experiment is not submitted for Approval");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			successmessagepage.ClickNoteBookLink();
			landingdashboardpage.waitForLoaderRemoval();

			String status = notebook.getExperimentStatus(ExperimentCode);

			if (status.equals("SUBMITTED")) {
				PR.log(Status.PASS, "Experiment Status is changed to submitted");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR.log(Status.FAIL, "not changed the status");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			ExtentTest PR2 = Extentreport.test.get().createNode("Submitting experiment Review rework");

			logout();
			login("tl");

			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			notebook.NavigateToExperimentViewer(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(2000);

			experimenteditorpage.ClickReviewSuggestImprovemnetButton();
			experimenteditorpage.EnterExperimetnReviewReworkComments("Experiment is submitted for Review rework");
			experimenteditorpage.EnterPassword(Password);
			experimenteditorpage.ClickOnConfrimSuggestImprovementbutton();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(3000);
			String mess2 = successmessagepage.getSuccessMessage();

			if (mess2.contains("rework with review")) {
				PR2.log(Status.PASS, "Experiemnt is submitted review Rework & Navigated to success message page");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR2.log(Status.FAIL, "Experiment is not submitted for Review rework");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			successmessagepage.ClickNoteBookLink();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(1000);

			String status2 = notebook.getExperimentStatus(ExperimentCode);

			if (status2.equals("REWORK")) {
				PR2.log(Status.PASS, "Experiment Status is changed to Rework");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR2.log(Status.FAIL, "not changed the status");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			logout();
			login("s1");

			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			notebook.NavigateToExperimentEditor(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(3000);

			ExtentTest PR3 = Extentreport.test.get().createNode("Submitting experiment for Review after Rework");

			experimenteditorpage.ClickOnSubmitForReviewButtonbutton();
			try {
				experimenteditorpage.ClickYesButtonOnAlertPopup();
			} catch (Exception e) {
				System.out.println("Aleart Popup is not displayed");
			}
			experimenteditorpage.SelectVerificationUser(Pre_TL);
			experimenteditorpage
					.EnterExperimetnSubmitReviewComments("Submitting the experiment for Review after rework");
			experimenteditorpage.EnterPassword(Password);
			experimenteditorpage.ClickOnConfrimSubmitReviewbutton();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(3000);
			String mess3 = successmessagepage.getSuccessMessage();
			if (mess3.contains("submitted for review")) {
				PR3.log(Status.PASS, "Experiemnt is submitted Review after rework & Navigated to success message page");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR3.log(Status.FAIL, "Experiment is not submitted for Review after rework");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			successmessagepage.ClickNoteBookLink();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(1000);
			String status3 = notebook.getExperimentStatus(ExperimentCode);

			if (status3.equals("SUBMITTED")) {
				PR3.log(Status.PASS, "Experiment Status is changed to Submitted");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR3.log(Status.FAIL, "not changed the status");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			logout();
			login("tl");

			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			notebook.NavigateToExperimentViewer(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(3000);
			ExtentTest PR4 = Extentreport.test.get().createNode("Approving the experiment");
			experimenteditorpage.ClickApproveExperimentButton();
			experimenteditorpage.SelectAim("Yes");
			experimenteditorpage.EnterExperimetnApproveComments("Experiment is approved");
			experimenteditorpage.EnterPassword(Password);
			experimenteditorpage.ClickConfrimApproveButton();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(3000);

			String mess4 = successmessagepage.getSuccessMessage();
			if (mess4.contains("approved successfully")) {
				PR4.log(Status.PASS, "Experiemnt is Approved & Navigated to success message page");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR4.log(Status.FAIL, "Experiment is not Approved");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			successmessagepage.ClickNoteBookLink();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(1000);
			String status4 = notebook.getExperimentStatus(ExperimentCode);

			if (status4.equals("APPROVED")) {
				PR4.log(Status.PASS, "Experiment Status is changed to Approved");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR4.log(Status.FAIL, "not changed the status");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			logout();
		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 12)
	public void TC_Chemia_5_1_Validate_Experiment_Cloning() {

		SoftAssert sa = new SoftAssert();

		try {

			login("s1");
			ExtentTest PR = Extentreport.test.get().createNode("Experiment Cloning");
			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);
			notebook.NavigateToExperimentViewer(ExperimentCode);
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(3000);

			experimenteditorpage.ClickCloneButton();
			experimenteditorpage.EnterCloneBatchSize("1000");
			experimenteditorpage.ClickCloneUOMDropdown();
			experimenteditorpage.SelectUOM("units");
			experimenteditorpage.EnterCloneUnitWeigth("1000");
			experimenteditorpage.ClickConfrimCloneButton();
			landingdashboardpage.waitForLoaderRemoval();
			Thread.sleep(3000);

			String mess = successmessagepage.getSuccessMessage();
			if (mess.contains("cloned successfully")) {
				PR.log(Status.PASS, "Experiemnt is cloned & Navigated to success message page");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			} else {
				PR.log(Status.FAIL, "Experiment is not cloned");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

//	@Test
//	public void TC_ChemiSa_5_1_Validate_Verification_And_VerificationRework_Experiment() {
//
//		SoftAssert sa = new SoftAssert();
//
//		try {
//			Pre_TL = "Mr. " + getDataFromProparties("TLFN") + " " + getDataFromProparties("TLLN");
//			Password = getDataFromProparties("password");
//			login("s1");
//			landingdashboardpage.NavigateToProject("APC");
//			projectpage.Navigatetonotebook("ATNB-1");
//			notebook.NavigateToExperimentEditor("APC/FD000039/025");
//
//			landingdashboardpage.waitForLoaderRemoval();
//			Thread.sleep(3000);
//			experimenteditorpage.ClickSubmitForVerificationButton();
//			try {
//				experimenteditorpage.ClickYesButtonOnAlertPopup();
//			} catch (Exception e) {
//				System.out.println("Aleart Popup is not displayed");
//			}
//			experimenteditorpage.SelectVerificationUser(Pre_TL);
//			experimenteditorpage
//					.EnterExperimetnSubmitVerificationComments("Submitting the experiment for verification");
//			experimenteditorpage.EnterPassword(Password);
//			experimenteditorpage.ClickOnConfrimSubmitVerification();
//			Thread.sleep(500);
//			landingdashboardpage.waitForLoaderRemoval();
//			Thread.sleep(3000);
//			successmessagepage.ClickNoteBookLink();
//			landingdashboardpage.waitForLoaderRemoval();
//			logout();
//			login("tl");
//			landingdashboardpage.NavigateToProject("APC");
//			projectpage.Navigatetonotebook("ATNB-1");
//			notebook.NavigateToExperimentViewer("APC/FD000039/025");
//			landingdashboardpage.waitForLoaderRemoval();
//			Thread.sleep(2000);
//			experimenteditorpage.ClickProcedureCommetsButton();
//			experimenteditorpage.EnterCommentsForProcedureSection("Procedure Comments are added for testing purpose");
//			experimenteditorpage.ClickAddProcedureButton();
//
//			Thread.sleep(1000);
//
//			experimenteditorpage.ClickOnSuggestImprovementbutton();
//			experimenteditorpage
//					.EnterExperimetnVerificationreworkComments("Experiment is submitted for verification rework");
//			experimenteditorpage.EnterPassword(Password);
//			experimenteditorpage.ClickOnConfrimSuggestImprovementbutton();
//			landingdashboardpage.waitForLoaderRemoval();
//			Thread.sleep(3000);
//			successmessagepage.ClickNoteBookLink();
//			landingdashboardpage.waitForLoaderRemoval();
//			Thread.sleep(1000);
//			logout();
//			login("s1");
//			landingdashboardpage.NavigateToProject("APC");
//			projectpage.Navigatetonotebook("ATNB-1");
//			notebook.NavigateToExperimentEditor("APC/FD000039/025");
//			landingdashboardpage.waitForLoaderRemoval();
//			Thread.sleep(3000);
//
//			experimenteditorpage.ClickProcedureCommetsButton();
//			Thread.sleep(2000);
//
//			experimenteditorpage.ClickCancelButton();
//			experimenteditorpage.ClickSubmitForVerificationButton();
//			try {
//				experimenteditorpage.ClickYesButtonOnAlertPopup();
//			} catch (Exception e) {
//				System.out.println("Aleart Popup is not displayed");
//			}
//			experimenteditorpage.SelectVerificationUser(Pre_TL);
//			experimenteditorpage.EnterExperimetnSubmitVerificationComments(
//					"Submitting the experiment for verification after rework");
//			experimenteditorpage.EnterPassword(Password);
//			experimenteditorpage.ClickOnConfrimSubmitVerification();
//			landingdashboardpage.waitForLoaderRemoval();
//			Thread.sleep(3000);
//
//			successmessagepage.ClickNoteBookLink();
//			landingdashboardpage.waitForLoaderRemoval();
//			Thread.sleep(1000);
//
//			logout();
//			login("tl");
//
//			landingdashboardpage.NavigateToProject("APC");
//			projectpage.Navigatetonotebook("ATNB-1");
//			notebook.NavigateToExperimentViewer("APC/FD000039/025");
//			landingdashboardpage.waitForLoaderRemoval();
//			Thread.sleep(3000);
//
//			experimenteditorpage.ClickProcedurePriviousCommetsButton();
//			experimenteditorpage.ClickCancelButton2();
//
//			experimenteditorpage.ClickOnVerifyExperimentButton();
//			experimenteditorpage.EnterPassword(Password);
//			experimenteditorpage.ClickOnConfrimVerificationbutton();
//			landingdashboardpage.waitForLoaderRemoval();
//			Thread.sleep(3000);
//
//			successmessagepage.ClickNoteBookLink();
//			landingdashboardpage.waitForLoaderRemoval();
//
//			logout();
//
//		} catch (Exception e) {
//			sa.fail("Context:" + e.getMessage());
//			e.printStackTrace();
//
//		} finally {
//			sa.assertAll();
//		}
//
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
 */
