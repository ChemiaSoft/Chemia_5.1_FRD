package com.chemia.formulation.testcases;

import java.io.IOException;
import java.util.Map;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.chemia.formulation.base.BaseTest;
import com.chemia.formulation.utils.ExcelUtilitys;

public class ExperimentEditorFunctionalTestCases extends BaseTest{
	
	
	private String dkey = Extentreport.getTodaysDateTime();
	private String SolidDosageForm, LiquidDosageForm, SemiSolidDosageForm, ProjetCode, NoteBookName, MFGMethod,
			ExperimentCode;
	private String[] MaterialCode = { "MTC-1", "MTC-2", "MTC-3" };
	private String[] API = { "API-1", "API-2", "API-3" };
	private String[] Exipient = { "Expn-1", "Expn-2", "Expn-3" };
	private String[] Source = { "Source-1", "Source-2", "Source-3" };
	private String[] TechnicalGrade = { "TechnicalGrade-1", "TechnicalGrage-2" };
	private String[] BatchNumber = { "BTnumber-1", "BTnumber-2", "BTnumber-3" };
	
	private Map<String, Object> data;
	public void ExperimentEditorFunctionalTestCases() throws Exception {
		ExcelUtils = new ExcelUtilitys();
		data = ExcelUtils.prepareRowData(cons.FRDTestData_File, "ExperimentData", 1);
		
	}
		

	@Test(priority = -1)
	public void Settings() {

		SoftAssert sa = new SoftAssert();
		try {
			login("qa");
			leftmenu.NavigateToFDSettingspage();
			// All the settings
			qasettingspage.UnCheckUploadFileAuthCheckBox();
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
		
		SolidDosageForm = (String) data.get("SolidDosageForm");
		
		
		
		try {

			login("s1");
			landingdashboardpage.NavigateToProject(ProjetCode);
			projectpage.Navigatetonotebook(NoteBookName);

			// Error messages
			notebook.ClickOnAddExpButton();
			notebook.ClickSaveExpbutton();
			nodecreation2("Clicked on save button without selecting the mandatory data",
					"Please select Experiment Type!", "Error message is displayed proparly",
					"Error message is not displayed (or) displayed wrong error message");
			Thread.sleep(1000);
			
			notebook.ClickExperimentTypeDroDown();
			notebook.SelectManfacturingType();
			notebook.ClickSaveExpbutton();
			nodecreation2("Clicked on save button Without dosage form",
					"Please Select Dosage Form", "Error message is displayed proparly",
					"Error message is not displayed (or) displayed wrong error message");
			
			
			notebook.ClickDosageFormDropdown();
			notebook.SelectDosageForm(SolidDosageForm);
			notebook.ClickSaveExpbutton();
			nodecreation2("Clicked on save button Without Batch Size",
					"Please Enter Experiment Batchsize", "Error message is displayed proparly",
					"Error message is not displayed (or) displayed wrong error message");
			
			notebook.EnterBatchSize("1000");
			notebook.ClickSaveExpbutton();
			nodecreation2("Clicked on save button Without Batch Size UOM",
					"Please select Batchsize Unit", "Error message is displayed proparly",
					"Error message is not displayed (or) displayed wrong error message");
			
			notebook.SelectUOM("units");
			nodecreation2("Clicked on save button Without Aim",
					"Please select Batchsize Unit", "Error message is displayed proparly",
					"Error message is not displayed (or) displayed wrong error message");
			
			

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

}
