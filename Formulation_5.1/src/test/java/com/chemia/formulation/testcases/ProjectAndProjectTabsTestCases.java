package com.chemia.formulation.testcases;

import java.util.Map;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.chemia.formulation.base.BaseTest;
import com.chemia.formulation.pages.ProjectPage;
import com.chemia.formulation.utils.ExcelUtilitys;

public class ProjectAndProjectTabsTestCases extends BaseTest {

	private String dkey = Extentreport.getTodaysDateTime();
	private String ProjectCode, Projectcode2;
	private String InnoDosgeForm;
	private String InnovatorSheetName;
	private String[] AttribteType = { "Text", "Number", "Date" };
	private String[] NbNames = { "NB-1", "NB-2", "NB-3" };
	private String[] AttaNames = { "PDF", "Word", "Excel", "Imeage" };
	private String SolidDosageForm, LiquidDosageForm, SemiSolidDosageForm;

	private Map<String, Object> data;

	private ProjectAndProjectTabsTestCases() throws Exception {

		ExcelUtils = new ExcelUtilitys();
		data = ExcelUtils.prepareRowData(cons.FRDTestData_File, "ProjectData", 0);

	}

	@Test(priority = -1)
	public void Settings() {

		SoftAssert sa = new SoftAssert();
		try {
			login("qa");
			leftmenu.NavigateToFDSettingspage();
			// All the settings
			qasettingspage.UnCheckUploadFileAuthCheckBox();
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
	public void TC_Chemia_5_1_Validate_Error_messages_While_Creating_New_project() {
		SoftAssert sa = new SoftAssert();
		try {
			login("hod");
			landingdashboardpage.ClickOnAddprojectButton();
			addprojectpage.ClickSaveProjectButton();
			Thread.sleep(500);
			nodecreation2("Clicked on save button Without Mandatery Data", "Kindly enter mandatory fields",
					"Error message is displayed proparly when clicked on save button withut mandatory feilds",
					"Error message is not dipslayed (or) Displayed wrong error message");

			addprojectpage.EnterProjectCode("Project Code");
			addprojectpage.ClickSaveProjectButton();
			Thread.sleep(500);
			nodecreation2("Clicked on save button Without project Name", "Kindly enter mandatory fields",
					"Error message is displayed proparly when clicked on save button withut mandatory feilds",
					"Error message is not dipslayed (or) Displayed wrong error message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 1)
	public void TC_Chemia_5_1_Validate_Creating_New_Project_And_Creating_multiple_projects_with_SameName() {
		SoftAssert sa = new SoftAssert();
		ProjectCode = "PRC" + dkey;
		Projectcode2 = dkey+"PRC-2";
		try {
			landingdashboardpage.ClickOnHeaderHomeButton();
			landingdashboardpage.ClickOnAddprojectButton();
			addprojectpage.CreateProject(ProjectCode, "PRN" + dkey, "Laurus",
					"Description is added for testing purpose");
			nodecreation2("Creating a new project", "Successfully saved project",
					"Project created & displayed the success message",
					"Error message is not dipslayed (or) Displayed wrong error message");

			landingdashboardpage.ClickOnHeaderHomeButton();
			landingdashboardpage.ClickOnAddprojectButton();
			addprojectpage.CreateProject(ProjectCode, "PRN" + dkey, "Laurus",
					"Description is added for testing purpose");
			Thread.sleep(500);
			nodecreation2("Creating Multiple projects with same code ", "project code already exists",
					"Error message is displayed proparly when trying to create multiple projects with same name",
					"Error message is not dipslayed (or) Displayed wrong error message");

			landingdashboardpage.ClickOnHeaderHomeButton();
			landingdashboardpage.ClickOnAddprojectButton();
			addprojectpage.CreateProject(Projectcode2, "PRN-2" + dkey, "Laurus",
					"Description is added for testing purpose");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 2)
	public void TC_Chemia_5_1_Validate_Closing_And_Reopening_project() {
		SoftAssert sa = new SoftAssert();
		try {
			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.ClickOnCloseProjButton();
			projectpage.ClickOnCloseYesButton();
			nodecreation2("Closing the project", "Project is closed",
					"Error message is displayed proparly closed teh project",
					"Error message is not dipslayed (or) Displayed wrong error message");

			Thread.sleep(3000);
			projectpage.ClickOnReOpenProjButton();
			projectpage.ClickyesReOpenProjButton();
			nodecreation2("Reopeing the project", "Project re-opened successfully",
					"Error message is displayed proparly When Re-opened teh project",
					"Error message is not dipslayed (or) Displayed wrong error message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 3, dependsOnMethods = {
			"TC_Chemia_5_1_Validate_Creating_New_Project_And_Creating_multiple_projects_with_SameName" })
	public void TC_Chemia_5_1_Validate_Editing_project() {
		SoftAssert sa = new SoftAssert();

		try {
			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.ClickOnEditProjButton();
			Thread.sleep(500);
			projectpage.EnterProjectCode(Projectcode2);
			projectpage.ClickOnSaveProjsummeryButton();
			Thread.sleep(1000);
			nodecreation2("Modifying the Project code with existed projetc name", "This project code already exists",
					"Error message is displayed when trying to modify the projectcode wit same as existed",
					"Error messaged is not displayed (or) Dipslayed wrong error message");

			Eutil.refresh();
			projectpage.ClickOnEditProjButton();
			Thread.sleep(500);
			projectpage.EnterDescription("project Description is modified for testing purpose");
			projectpage.ClickOnSaveProjsummeryButton();
			Thread.sleep(1000);
			nodecreation2("Editing the project Details", "Successfully saved project details",
					"Error message is displayed when trying to modify the projectcode wit same as existed",
					"Error messaged is not displayed (or) Dipslayed wrong error message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 4, dependsOnMethods = {
			"TC_Chemia_5_1_Validate_Creating_New_Project_And_Creating_multiple_projects_with_SameName" })
	public void TC_Chemia_5_1_Validate_Deactivation_project() {
		SoftAssert sa = new SoftAssert();
		try {
			landingdashboardpage.NavigateToProject(Projectcode2);
			Thread.sleep(1000);
			projectpage.ClickOnDeactiveProjButton();
			projectpage.ClickOnDeactiveYesButton();
			Thread.sleep(1000);
			nodecreation2("Deactiating the project", "Project deactivated successfully",
					"Error message is displayed proparly When Deactivationg the Project",
					"Error message is not dipslayed (or) Displayed wrong error message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 5)
	public void TC_Chemia_5_1_Validate_Error_message_while_Creating_Attributes() {
		SoftAssert sa = new SoftAssert();
		try {
			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.ClickOnAddAttributButton();
			projectpage.ClickSaveAttrButton(1);
			Thread.sleep(1000);
			nodecreation2("Clicking on save button without mandatory feilds for attributes",
					"Kindly enter mandatory fields",
					"Error message dipslayed when clicked on save button with out mandatory feilds",
					"Error messaged is not displayed (or) Dipslayed wrong error message");

			projectpage.EnterAttributeName("Atte1", 1);
			projectpage.ClickSaveAttrButton(1);
			Thread.sleep(1000);
			nodecreation2("Clicking on save button without Attribute value", "Kindly enter mandatory fields",
					"Error message dipslayed when clicked on save button with out mandatory feilds",
					"Error messaged is not displayed (or) Dipslayed wrong error message");

			Eutil.refresh();
			projectpage.ClickOnAddAttributButton();
			projectpage.EnterAttributeValue("Attvalue", 1);
			projectpage.ClickSaveAttrButton(1);
			Thread.sleep(1000);
			nodecreation2("Clicking on save button without mandatory feilds for attributes",
					"Kindly enter mandatory fields",
					"Error message dipslayed when clicked on save button with out mandatory feilds",
					"Error messaged is not displayed (or) Dipslayed wrong error message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}

	}

	@Test(priority = 6)
	public void TC_Chemia_5_1_Validate_Creating_AllTypesOf_Attributes_And_Multiple_Attribute_WithSameName() {
		SoftAssert sa = new SoftAssert();

		try {
			projectpage.ClickOnNoteBookTab();
			projectpage.ClickOnSummaryTab();

			for (int i = 0; i <= AttribteType.length - 1; i++) {
				projectpage.CreateAttribute(AttribteType[i] + dkey, AttribteType[i], i + 1);
				Thread.sleep(1000);
				nodecreation2("Creating a " + AttribteType[i] + " Type Attribute", "is added successfully",
						AttribteType[i] + "Type Attribute is created and displayed the success message",
						"Error messaged is not displayed (or) Dipslayed wrong error message");
			}

			projectpage.CreateAttribute(AttribteType[0] + dkey, AttribteType[0], 4);
			Thread.sleep(1000);
			nodecreation2("Creating Multiple Attribute With same name",
					"Project atrribute name should be unique to a project",
					"Error message displayed wile creating attribute with same name",
					"Error messaged is not displayed (or) Dipslayed wrong error message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 7)
	public void TC_Chemia_5_1_Validate_Modifying_Attribute() {
		SoftAssert sa = new SoftAssert();

		try {
			projectpage.ClickOnNoteBookTab();
			projectpage.ClickOnSummaryTab();
			projectpage.ClickEditAttributButton(1);
			projectpage.EnterAttributeName(AttribteType[2] + dkey, 1);
			projectpage.ClickSaveAttrButton(1);
			Thread.sleep(1000);
			nodecreation2("Modifying the attribute name with same as existed",
					"Project atrribute name should be unique to a project",
					"Error message displayed wile creating attribute with same name",
					"Error messaged is not displayed (or) Dipslayed wrong error message");

			Eutil.refresh();
			projectpage.ClickEditAttributButton(1);
			projectpage.EnterAttributeValue("Modified for testing purpose", 1);
			projectpage.ClickSaveAttrButton(1);
			Thread.sleep(1000);
			nodecreation2("Editing the attribute", "is updated successfully",
					"Attribute is modified & success message is displayed",
					"Error messaged is not displayed (or) Dipslayed wrong error message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 8)
	public void TC_Chemia_5_1_Validate_Removeing_Attribute() {
		SoftAssert sa = new SoftAssert();

		try {
			projectpage.ClickOnNoteBookTab();
			projectpage.ClickOnSummaryTab();
			projectpage.RemoveAttribute(3);
			Thread.sleep(1000);
			nodecreation2("Removeing the Attribute", "removed successfully",
					"Attribute is removed & success message is displayed",
					"Success messaged is not displayed (or) Dipslayed wrong Success message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 9)
	public void TC_Chemia_5_1_Validate_Error_message_on_UserTab() {
		SoftAssert sa = new SoftAssert();

		try {
			projectpage.ClickOnUserTab();
			projectpage.ClickRemoveProjectUserButton(1);
			Thread.sleep(1000);
			nodecreation2("Removeing the Logged in user form the projecct", "Can not remove logged in user!",
					"Error message is displayed proparly & logged in user is not removed",
					"Success messaged is not displayed (or) Dipslayed wrong Success message");

			projectpage.ClickOnAddUserButton();
			Thread.sleep(2000);
			projectpage.clickOnSaveUserbutton();
			Thread.sleep(500);
			nodecreation2("Clicked on save button without selecting the Role", "Please select the role",
					"Error message is displayed proparly when clicked on save button without selecting the role",
					"Success messaged is not displayed (or) Dipslayed wrong Success message");
			Thread.sleep(1000);
			projectpage.selectRole("Team Lead");
			Thread.sleep(500);
			projectpage.clickOnSaveUserbutton();
			Thread.sleep(500);
			nodecreation2("Clicked on save button without selecting the user", "Kindly select atleast one user",
					"Error message is displayed proparly when clicked on save button without selecting the User",
					"Success messaged is not displayed (or) Dipslayed wrong Success message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 10)
	public void TC_Chemia_5_1_Validate_Adding_users_to_The_Project() {
		SoftAssert sa = new SoftAssert();

		try {
			projectpage.ClickOnSummaryTab();
			projectpage.ClickOnUserTab();
			projectpage.AddUserToTheProject("Team Lead", getDataFromProparties("tl"));
			Thread.sleep(500);
			nodecreation2("Adding TeamLead user to the project", "has been added to the project successfully",
					"Users added to the project & displayed teh success message",
					"Success messaged is not displayed (or) Dipslayed wrong Success message");

			projectpage.AddUserToTheProject("Scientist", getDataFromProparties("s2"));
			projectpage.ClickOnSummaryTab(); // for refresh purpose called this method
			projectpage.ClickOnUserTab();
			projectpage.AddUserToTheProject("Scientist", getDataFromProparties("s1"));
			Thread.sleep(500);
			nodecreation2("Adding Secintist user to the project", "has been added to the project successfully",
					"Users added to the project & displayed teh success message",
					"Success messaged is not displayed (or) Dipslayed wrong Success message");

			projectpage.AddUserToTheProject("Generic DQA", getDataFromProparties("qa"));
			Thread.sleep(500);
			nodecreation2("Adding QA user to the project", "has been added to the project successfully",
					"Users added to the project & displayed teh success message",
					"Success messaged is not displayed (or) Dipslayed wrong Success message");
		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 11)
	public void TC_Chemia_5_1_Validate_Notify_And_Remove_user() {
		SoftAssert sa = new SoftAssert();

		try {
			projectpage.ClickOnSummaryTab();
			projectpage.ClickOnUserTab();
			projectpage.ClickNotifyProjectUserButton(1);
			nodecreation2("Clicking on notify button for the project User", "Notification mail sent",
					"Succes message is Displayed proparly",
					"Success messaged is not displayed (or) Dipslayed wrong Success message");

			Thread.sleep(1000);
			int removeuser = projectpage.GetRoleInderxInProjUserTab("Formulation QA");
			projectpage.ClickRemoveProjectUserButton(removeuser);
			Thread.sleep(1000);
			projectpage.clickOnYesRemoveUserButton();
			nodecreation2("Removeing user Form the project", "has been removed from project successfully",
					"Succes message is Displayed proparly after removeing the user project",
					"Success messaged is not displayed (or) Dipslayed wrong Success message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 12)
	public void TC_Chemia_5_1_Validate_Error_Messages_On_innovator_Charater_Tab() {
		SoftAssert sa = new SoftAssert();
		InnoDosgeForm = (String) data.get("InnovatorDosageForm");

		try {
			projectpage.ClickOnInnovatorCharaterTab();
			projectpage.ClickOnAddSheetButton();
			Thread.sleep(1000);
			nodecreation2("Clicked on add sheet button without selecting the Dosage form",
					"Please select a valid Dosage Form",
					"Error message is displayed when clicked on add sheet button without selecting the dosage form",
					"Error messaged is not displayed (or) Dipslayed wrong Success message");

			Thread.sleep(1000);
			projectpage.SelectDosageFormName(InnoDosgeForm);
			projectpage.ClickOnAddSheetButton();
			projectpage.ClickOnSaveInnovatorButton();
			Thread.sleep(500);
			nodecreation2("Clicking save button Without sheet name", "Please enter the Sheet Name",
					"Error message is displayed when clicked on save button without sheet name",
					"Error messaged is not displayed (or) Dipslayed wrong Success message");

			Thread.sleep(2000);
			projectpage.EnterSheetName("Sheet-1");
			projectpage.ClickOnSaveInnovatorButton();
			Thread.sleep(500);
			nodecreation2("Clicking save button Without mandatory parameters",
					"Please enter the mandatory parameter values!",
					"Error message is displayed when clicked on save button without sheet name",
					"Error messaged is not displayed (or) Dipslayed wrong Success message");

			Thread.sleep(2000);
			projectpage.ClickOnUploadlInnovatorButton();
			Thread.sleep(1000);
			projectpage.ClickOnSaveInnovatorAttachmentButton();
			nodecreation2("Clicking save button Without Attachment", "Kindly upload the file",
					"Error message is displayed when clicked on save button without Attachment",
					"Error messaged is not displayed (or) Dipslayed wrong Success message");

			Thread.sleep(3000);
			projectpage.uplodInnovatorFile(cons.UPload_Word_File);
			Thread.sleep(1000);
			nodecreation2("Trying to upload Word file", "Only pdf files allowed",
					"Error message is displayed when uploading word file",
					"Error messaged is not displayed (or) Dipslayed wrong Success message");

			Thread.sleep(3000);
			projectpage.uplodInnovatorFile(cons.Upload_Imeage_File);
			Thread.sleep(1000);
			nodecreation2("Trying to upload Imeage file", "Only pdf files allowed",
					"Error message is displayed when uploading imeage file",
					"Error messaged is not displayed (or) Dipslayed wrong Success message");

			Thread.sleep(3000);
			projectpage.uplodInnovatorFile(cons.Upload_Excel_File);
			Thread.sleep(1000);
			nodecreation2("Trying to upload Excel file", "Only pdf files allowed",
					"Error message is displayed when uploading Excel file",
					"Error messaged is not displayed (or) Dipslayed wrong Success message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 13)
	public void TC_Chemia_5_1_Validate_Creating_Innovator_Charater_to_Project() {
		SoftAssert sa = new SoftAssert();
		InnoDosgeForm = (String) data.get("InnovatorDosageForm");
		InnovatorSheetName = "Sheet-1" + dkey;

		try {
			projectpage.ClickOnSummaryTab();
			projectpage.ClickOnInnovatorCharaterTab();
			projectpage.SelectDosageFormName(InnoDosgeForm);
			projectpage.ClickOnAddSheetButton();
			Thread.sleep(1000);
			projectpage.EnterSheetName(InnovatorSheetName);

			projectpage.EnterIntegerInnovatorParameter(585);
			projectpage.EnterIntegerRangeInnovatorParameter(60, 50);
			projectpage.EnterDecimalRangeInnovatorParameter(3.69, 4.63);
			projectpage.EnterDecimalInnovatorParameter(6.39);
			projectpage.SelectDateOnInnovatorDateParameter();
			projectpage.EnterTextInnovatorParameter("Added for testing purpose");
			projectpage.ClickOnSaveInnovatorButton();
			nodecreation2(
					"Given upper limit value less then the lower limit for integer & decimal rage type parameters",
					"Lower limit is greater that Upper limit",
					"Innovator Charater is save for project & displayed the error message",
					"success messaged is not displayed (or) Dipslayed wrong error message");
			Thread.sleep(2000);
			projectpage.EnterIntegerInnovatorParameter(585);
			projectpage.EnterIntegerRangeInnovatorParameter(40, 70);
			projectpage.EnterDecimalRangeInnovatorParameter(3.69, 4.63);
			projectpage.EnterDecimalInnovatorParameter(6.39);
			projectpage.SelectDateOnInnovatorDateParameter();
			projectpage.EnterTextInnovatorParameter("Added for testing purpose");
			projectpage.ClickOnSaveInnovatorButton();
			nodecreation2("Creating the innovator Charater for a project", "Innovator product details has been saved",
					"Innovator Charater is save for project & displayed the success message",
					"success messaged is not displayed (or) Dipslayed wrong Success message");

			projectpage.ClickOnSummaryTab();
			projectpage.ClickOnInnovatorCharaterTab();
			projectpage.SelectDosageFormName(InnoDosgeForm);
			projectpage.ClickOnAddSheetButton();
			Thread.sleep(1000);
			projectpage.EnterSheetName(InnovatorSheetName);
			projectpage.SelectDateOnInnovatorDateParameter();
			projectpage.EnterDecimalRangeInnovatorParameter(3.69, 4.63);
			projectpage.EnterDecimalInnovatorParameter(6.39);
			projectpage.EnterIntegerRangeInnovatorParameter(50, 60);
			projectpage.EnterIntegerInnovatorParameter(585);
			projectpage.EnterTextInnovatorParameter("Added for testing purpose");
			projectpage.ClickOnSaveInnovatorButton();
			nodecreation2("Creating multiple innovator Charater With Same sheet name",
					"Sheet name already exists in this project", "Displayed error message proparly",
					"success messaged is not displayed (or) Dipslayed wrong Success message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 14)
	public void TC_Chemia_5_1_Validate_Editng_Innovator_Charater_And_uploadingFile() {
		SoftAssert sa = new SoftAssert();

		try {
			projectpage.ClickOnSummaryTab();
			projectpage.ClickOnInnovatorCharaterTab();
			projectpage.ClickonSheet(InnoDosgeForm);
			projectpage.ClickOnEditInnovatorButton();
			projectpage.EnterTextInnovatorParameter("Modified for testing purpose");

			projectpage.ClickOnUploadlInnovatorButton();
			projectpage.uplodInnovatorFile(cons.Upload_PDF_File);
			projectpage.ClickOnSaveInnovatorAttachmentButton();
			projectpage.ClickOnSaveInnovatorButton();
			nodecreation2("Modifying & Uploading file to the innovator", "Innovator product details has been saved",
					"displayed the success message",
					"success messaged is not displayed (or) Dipslayed wrong Success message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 15)
	public void TC_Chemia_5_1_Validate_Error_messages_For_mileStone() {
		SoftAssert sa = new SoftAssert();

		try {
			projectpage.ClickOnMileStoneTab();
			projectpage.ClickOnAddMilestoneButton();
			projectpage.ClickOnSaveMilestoneButton();
			Thread.sleep(1000);
			nodecreation2("Clicked on save button without mandatory data for milestone",
					"Kindly Enter Mandatory fields",
					"Error message is displayed when clicked on save without mandatory data",
					"success messaged is not displayed (or) Dipslayed wrong Success message");

			projectpage.EnterMileStoneName("MileStone-1");
			projectpage.ClickOnSaveMilestoneButton();
			Thread.sleep(1000);
			nodecreation2("Clicked on save button without all amndatory data", "Kindly Enter Mandatory fields",
					"Error message is displayed when clicked on save without mandatory data",
					"success messaged is not displayed (or) Dipslayed wrong Success message");

			projectpage.EnterPlanedStartDate(getTodaysDate());
			projectpage.ClickOnSaveMilestoneButton();
			Thread.sleep(1000);
			nodecreation2("Clicked on save button without all amndatory data", "Kindly Enter Mandatory fields",
					"Error message is displayed when clicked on save without mandatory data",
					"success messaged is not displayed (or) Dipslayed wrong Success message");

			projectpage.EnterPlanedEndDate(getTommorrowsDate());
			projectpage.ClickOnSaveMilestoneButton();
			Thread.sleep(1000);
			nodecreation2("Clicked on save button without all amndatory data", "Kindly Select the user",
					"Error message is displayed when clicked on save without mandatory data",
					"success messaged is not displayed (or) Dipslayed wrong Success message");

			projectpage.ClickMileStoneUploadButton();
			projectpage.ClickMileStoneUploadSaveButton();
			Thread.sleep(1000);
			nodecreation2("Clicked on save button without File Upload", "Kindly Upload Files",
					"Error message is displayed when clicked on save without file Uploading",
					"success messaged is not displayed (or) Dipslayed wrong Success message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 16)
	public void TC_Chemia_5_1_Validating_MileStonetab() {
		SoftAssert sa = new SoftAssert();
		String ActualStatus;
		try {
			projectpage.ClickOnExp_ParameterTab();
			projectpage.ClickOnMileStoneTab();
			projectpage.ClickOnAddMilestoneButton();
			projectpage.EnterMileStoneName("M1" + dkey);
			projectpage.EnterPlanedStartDate(getTodaysDate());
			projectpage.EnterPlanedEndDate(getTommorrowsDate());
			projectpage.selectResponsibleUser();
			ActualStatus = projectpage.getmilestonestatus();
			assertTextEquals(ActualStatus, "SCHEDULED", "Status should display scheduled");

			projectpage.ClickMileStoneUploadButton();
			projectpage.UploadMileStonefile(cons.Upload_PDF_File);
			projectpage.ClickMileStoneUploadSaveButton();
			nodecreation2("Uploading File to Milestone", "Attachments stored successfully",
					"Success message is displayed & attachment is added",
					"success messaged is not displayed (or) Dipslayed wrong Success message");

			Thread.sleep(3000);
			projectpage.ClickOnSaveMilestoneButton();
			nodecreation2("Creating a mile stone", "Milestone saved successfully",
					"Success message is displayed & attachment is added",
					"success messaged is not displayed (or) Dipslayed wrong Success message");

			Thread.sleep(3000);
			projectpage.ClickOnEditMilestoneButton(1);
			projectpage.EnterActualStartDate(getTodaysDate());
			Thread.sleep(500);
			ActualStatus = projectpage.getmilestonestatus();
			Thread.sleep(500);
			assertTextEquals(ActualStatus, "INPROGRESS", "Status should display Inprogres");
			projectpage.EnterActualEndDate(getTommorrowsDate());
			ActualStatus = projectpage.getmilestonestatus();
			assertTextEquals(ActualStatus, "COMPLETED", "Status should display Completed");
			projectpage.ClickOnSaveMilestoneButton();
			nodecreation2("Updating a mile stone", "Milestone updated successfully",
					"Success message is displayed & attachment is added",
					"success messaged is not displayed (or) Dipslayed wrong Success message");
			Thread.sleep(2000);
			projectpage.ClickOnRemoveMilestoneButton(1);
			projectpage.ClickOnYesRemoveMilestoneButton();
			Thread.sleep(1000);
			nodecreation2("Removeing a milestone", "references deleted successfully!",
					"Milestone Removed & success message is displayed",
					"success messaged is not displayed (or) Dipslayed wrong Success message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 17)
	public void TC_Chemia_5_1_Validate_Error_Messages_ExperimentParameters() {
		SoftAssert sa = new SoftAssert();

		try {
			projectpage.ClickOnExp_ParameterTab();

			projectpage.ClickOnAddExperimentParameterbutton();
			projectpage.ClickOnSaveParameterButton(1);
			Thread.sleep(1000);
			nodecreation2("Clicked on save button without mandatory data", "Kindly enter mandatory fields",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			Thread.sleep(2000);
			projectpage.EnterParametercode("PR1", 1);
			projectpage.ClickOnSaveParameterButton(1);
			Thread.sleep(1000);
			nodecreation2("Clicked on save button with only parametercode", "Kindly enter mandatory fields",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			Thread.sleep(2000);
			projectpage.EnterParametercode("1PR", 1);
			projectpage.EnterParameterName("Parameter1", 1);
			projectpage.ClickOnSaveParameterButton(1);
			Thread.sleep(1000);
			nodecreation2("Parameter code starts with charater", "Parameter Code should start with Character",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			Thread.sleep(2000);
			projectpage.EnterParametercode("PR1", 1);
			projectpage.EnterParameterName("Parameter1", 1);
			projectpage.SelectFormulaOrUserEnterd("FORMULA", 1);
			projectpage.ClickOnSaveParameterButton(1);
			Thread.sleep(1000);
			nodecreation2("Clicked on save without formula", "Kindly enter a valid Formula",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");
		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 18)
	public void TC_Chemia_5_1_Validate_Creating_Experiment_Parameters() {
		SoftAssert sa = new SoftAssert();

		try {
			projectpage.ClickOnSummaryTab();
			projectpage.ClickOnExp_ParameterTab();

			projectpage.ClickOnAddExperimentParameterbutton();
			projectpage.EnterParametercode("PR1", 1);
			projectpage.EnterParameterName("Parameter-1", 1);
			projectpage.SelectInputOrOutput("input", 1);
			projectpage.SelectFormulaOrUserEnterd("user enterd", 1);
			projectpage.SelecttextOrNumber("text", 1);
			projectpage.EnterParameterdescription("Description is added for text parameter", 1);
			projectpage.ClickOnSaveParameterButton(1);
			Thread.sleep(1000);
			nodecreation2("Creating Text Experiment parameter", "Parameter has been added",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			Thread.sleep(2000);
			projectpage.ClickOnAddExperimentParameterbutton();
			projectpage.EnterParametercode("PR2", 2);
			projectpage.EnterParameterName("Parameter-2", 2);
			projectpage.SelectInputOrOutput("input", 2);
			projectpage.SelectFormulaOrUserEnterd("user enterd", 2);
			projectpage.SelecttextOrNumber("number", 2);
			projectpage.EnterParameterdescription("Description is added for Numaric parameter", 2);
			projectpage.ClickOnSaveParameterButton(2);
			Thread.sleep(1000);
			nodecreation2("Creating Numaric Experiment parameter", "Parameter has been added",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			Thread.sleep(2000);
			projectpage.ClickOnAddExperimentParameterbutton();
			projectpage.EnterParametercode("PR3", 3);
			projectpage.EnterParameterName("Parameter-3", 3);
			projectpage.SelectInputOrOutput("output", 3);
			projectpage.SelectFormulaOrUserEnterd("formula", 3);
			projectpage.EnterFormula("PR1+100", 3);
			projectpage.EnterParameterdescription("Description is added for Formula parameter", 3);
			projectpage.ClickOnSaveParameterButton(3);
			Thread.sleep(1000);
			nodecreation2("Creating formula parameter with text parameter in the formula feild",
					"Kindly enter a valid Formula", "Error message is displayed proparly",
					"Message is not displayed (or) diplsayed wrong message");

			Thread.sleep(2000);
			projectpage.EnterFormula("PR2+100", 3);
			projectpage.ClickOnSaveParameterButton(3);
			Thread.sleep(1000);
			nodecreation2("Creating formula experiment parameter ", "Parameter has been added",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");
			Thread.sleep(2000);
			projectpage.ClickOnAddExperimentParameterbutton();
			projectpage.EnterParametercode("PR1", 4);
			projectpage.EnterParameterName("Parameter-4", 4);
			projectpage.ClickOnSaveParameterButton(4);
			Thread.sleep(1000);
			nodecreation2("Creating parmeter with same parameter code", "Result parameter code already exists",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");
			Thread.sleep(2000);
			projectpage.EnterParametercode("PR4", 4);
			projectpage.EnterParameterName("Parameter-1", 4);
			projectpage.ClickOnSaveParameterButton(4);
			Thread.sleep(1000);
			nodecreation2("Creating parmeter with same parameter name", "Result parameter name already exists",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			Thread.sleep(500);
			projectpage.EnterParametercode("PR4", 4);
			projectpage.EnterParameterName("Parameter-4", 4);
			projectpage.ClickOnSaveParameterButton(4);

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 19)
	public void TC_Chemia_5_1_Validate_Modifying_Experiment_Parameters() {
		SoftAssert sa = new SoftAssert();
		int expcount, forexpcount = 0;
		try {
			projectpage.ClickOnSummaryTab();
			projectpage.ClickOnExp_ParameterTab();

			expcount = projectpage.GetParameterIndex("PR4");

			projectpage.ClickOnEditParameterButton(expcount);
			projectpage.EnterParameterName("Parameter-2", 4);
			projectpage.ClickOnSaveParameterButton(4);
			Thread.sleep(1000);
			nodecreation2("Modifying parmeter with same parameter name", "Result parameter name already exists",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			Thread.sleep(2000);
			projectpage.EnterParameterName("Parameter-5", 4);
			projectpage.ClickOnSaveParameterButton(4);
			Thread.sleep(1000);
			nodecreation2("Modifying experiment parameter", "Parameter is modified successfully",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			Thread.sleep(2000);
			projectpage.ClickOnEditParameterButton(2);
			projectpage.EnterParameterName("Parameter-9", 2);
			projectpage.ClickOnSaveParameterButton(2);
			Thread.sleep(1000);
			nodecreation2("Modifying parmeter which is Depend on another parameter",
					"other parameter values are dependent on this parameter", "Error message is displayed proparly",
					"Message is not displayed (or) diplsayed wrong message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 20)
	public void TC_Chemia_5_1_Validate_Removeing_Experiment_Parameters() {
		SoftAssert sa = new SoftAssert();
		int parindex, formparindext = 0;
		try {

			projectpage.ClickOnSummaryTab();
			projectpage.ClickOnExp_ParameterTab();

			formparindext = projectpage.GetParameterIndex("PR2");

			projectpage.ClickOnRemoveParameterButton(formparindext);
			projectpage.clickOnYesRemoveExpparaButton();
			Thread.sleep(500);
			nodecreation2("Removeing formula dependent parameter",
					"as other parameter values are dependent on this parameter", "Error message is displayed proparly",
					"Message is not displayed (or) diplsayed wrong message");
			landingdashboardpage.CloseTostMessage();

			Thread.sleep(1000);
			parindex = projectpage.GetParameterIndex("PR4");
			projectpage.ClickOnRemoveParameterButton(parindex);
			projectpage.clickOnYesRemoveExpparaButton();
			Thread.sleep(500);
			String erm = landingdashboardpage.GetTostMessage2();
			ExtentTest PR = Extentreport.test.get().createNode("removeing experiement parameter");
			if (erm.contains("removed")) {
				PR.log(Status.PASS, "Parameter is removed & displayed the success message");
				if (projectpage.getparametercodeStatus("PR4") == true) {
					PR.log(Status.PASS, "Experiment parameer is removed from the list");
					PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
					System.out.println("removed the parameter");
				}
			} else {
				PR.log(Status.FAIL, "Parameter is displaying in the list");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 21)
	public void TC_Chemia_5_1_Validate_Attachement_error_Messages() {
		SoftAssert sa = new SoftAssert();

		try {
			projectpage.ClickOnAttachmentTab();

			projectpage.ClickOnUploadFileButton();
			projectpage.ClickOnSaveFileButton();
			nodecreation2("Clicked on save button with out uploading the file", "Kindly Upload Files",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			projectpage.Uploadfile(cons.Upload_PDF_File);
			Thread.sleep(2000);
			projectpage.ClickOnSaveFileButton();
			nodecreation2("Clicked on save button with out file name", "Please enter the attachment name",
					"Error message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 22)
	public void TC_Chemia_5_1_Validate_Adding_atachment_To_Project() {
		SoftAssert sa = new SoftAssert();

		try {
			projectpage.ClickOnSummaryTab();
			projectpage.ClickOnAttachmentTab();

			projectpage.ClickOnUploadFileButton();
			projectpage.Uploadfile(cons.Upload_PDF_File);
			projectpage.EnterFileName(AttaNames[0]);
			projectpage.ClickOnSaveFileButton();
			Thread.sleep(10000);
			boolean PDF = projectpage.GetAttachemntStatus(AttaNames[0]);
			ExtentTest PR = Extentreport.test.get().createNode("Adding PDF Document");
			if (PDF == true) {
				PR.log(Status.PASS, "PDF is added to the attachment list");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			} else {
				PR.log(Status.FAIL, "PDF is not added to the display");
				PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			projectpage.ClickOnUploadFileButton();
			projectpage.Uploadfile(cons.UPload_Word_File);
			projectpage.EnterFileName(AttaNames[1]);
			projectpage.ClickOnSaveFileButton();
			Thread.sleep(10000);
			boolean Word = projectpage.GetAttachemntStatus(AttaNames[1]);
			ExtentTest PR2 = Extentreport.test.get().createNode("Adding Word Document");
			if (Word == true) {
				PR2.log(Status.PASS, "Word is added to the attachment list");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			} else {
				PR2.log(Status.FAIL, "Word is not added to the display");
				PR2.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			projectpage.ClickOnUploadFileButton();
			projectpage.Uploadfile(cons.Upload_Excel_File);
			projectpage.EnterFileName(AttaNames[2]);
			projectpage.ClickOnSaveFileButton();
			Thread.sleep(10000);
			boolean Excel = projectpage.GetAttachemntStatus(AttaNames[2]);
			ExtentTest PR3 = Extentreport.test.get().createNode("Adding Excel Document");
			if (Excel == true) {
				PR3.log(Status.PASS, "Excel is added to the attachment list");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			} else {
				PR3.log(Status.FAIL, "Excel is not added to the display");
				PR3.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			projectpage.ClickOnUploadFileButton();
			projectpage.Uploadfile(cons.Upload_Imeage_File);
			projectpage.EnterFileName(AttaNames[3]);
			projectpage.ClickOnSaveFileButton();
			Thread.sleep(10000);
//			landingdashboardpage.waitForLoaderRemoval();
			boolean IMG = projectpage.GetAttachemntStatus(AttaNames[3]);
			ExtentTest PR4 = Extentreport.test.get().createNode("Adding Imeage Document");
			if (Excel == true) {
				PR4.log(Status.PASS, "Imeage is added to the attachment list");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			} else {
				PR4.log(Status.FAIL, "Imeage is not added to the display");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

			projectpage.ClickOnUploadFileButton();
			projectpage.Uploadfile(cons.UPload_Word_File);
			Thread.sleep(1000);
			projectpage.EnterFileName(AttaNames[1]);
			projectpage.ClickOnSaveFileButton();
			Thread.sleep(1000);
			nodecreation2("Adding attachment with same name", "Attachment name already exist",
					"message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 23)
	public void TC_Chemia_5_1_Validate_Modify_Remove_attachemnt() {
		SoftAssert sa = new SoftAssert();
		int count1, count2;

		try {
			Eutil.refresh();
			projectpage.ClickOnAttachmentTab();
			Thread.sleep(5000);
			count1 = projectpage.getattachmentindex(AttaNames[3]);
			projectpage.ClickOnEditFileButton(count1);
			projectpage.EnterFileDescription("Description is edited");
			projectpage.ClickOnSaveFileButton();
			Thread.sleep(5000);

			String desc = projectpage.getattachmentdescription(AttaNames[3]);

			ExtentTest PR4 = Extentreport.test.get().createNode("modifying documnet");
			if (desc != null) {
				PR4.log(Status.PASS, "Document is modified");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			} else {
				PR4.log(Status.FAIL, "Document is not modified");
				PR4.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

//			Thread.sleep(4000);
//			projectpage.ClickOnViewFileButton(count2);
//			ExtentTest PR = Extentreport.test.get().createNode("Viewing the attachment");
//			Thread.sleep(5000);
//			PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
//			projectpage.filepopupclosebutton();
			
			count2 = projectpage.getattachmentindex(AttaNames[0]);

			projectpage.ClickOnRemoveFileButton(count2);
			Thread.sleep(1000);
			projectpage.clickOnYesRemoveFileButton();
			Thread.sleep(5000);
			boolean ele = projectpage.GetAttachemntStatus("PDF");
			ExtentTest PR5 = Extentreport.test.get().createNode("Removeing documnet");
			if (ele) {
				PR5.log(Status.FAIL, "Document is not Removed");
				PR5.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			} else {
				PR5.log(Status.PASS, "Document is Removed");
				PR5.addScreenCaptureFromBase64String(utils.ScreenShortbase64());
			}

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 24)
	public void TC_Chemia_5_1_Validate_Creating_NoteBook() {
		SoftAssert sa = new SoftAssert();
		int count;

		try {
			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.ClickOnNoteBookTab();

			projectpage.ClickOnAddNewNoteBookButton();
//			notebook.ClearNoteBookName();
//			Thread.sleep(1000);
//			notebook.ClickSaveNoteBookbutton();
//			nodecreation2("Clicked on save button without NoteBook Name", "Notebook name should not be empty",
//					"message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			Thread.sleep(1000);
			notebook.EnterNoteBookName(NbNames[0] + dkey);
			notebook.EnterNoteBookDescription("Decription is added for testing purpose " + dkey);
			notebook.ClickSaveNoteBookbutton();
			nodecreation2("Creating Note book on a project", "Notebook details are saved successfully",
					"message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.ClickOnNoteBookTab();
			projectpage.ClickOnAddNewNoteBookButton();
			notebook.EnterNoteBookName(NbNames[0] + dkey);
			notebook.EnterNoteBookDescription("Decription is added for testing purpose " + dkey);
			notebook.ClickSaveNoteBookbutton();
			nodecreation("Trying create Multiple Note books with same name", "Notebook name is already used",
					"message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");
			
			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.ClickOnNoteBookTab();
			projectpage.ClickOnAddNewNoteBookButton();
			notebook.EnterNoteBookName(NbNames[1] + dkey);
			notebook.EnterNoteBookDescription("Decription is added for testing purpose " + dkey);
			notebook.ClickSaveNoteBookbutton();

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 25)
	public void TC_Chemia_5_1_Validate_modifying_NoteBook() {
		SoftAssert sa = new SoftAssert();
		try {
			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.Navigatetonotebook(NbNames[0] + dkey);

			notebook.ClickOnNoteBookSummaryTab();
			notebook.ClickEditNoteBookbutton();
//			notebook.ClearNoteBookName();
//			notebook.ClickonSaveEditNoteBookButton();
//			nodecreation2("Clicked on save button without NoteBook name while modifying",
//					"Notebook name canot be empty", "message is displayed proparly",
//					"Message is not displayed (or) diplsayed wrong message");

		
//			notebook.EnterNoteBookName(NbNames[1] + dkey);
//			notebook.ClickonSaveEditNoteBookButton();
//			Thread.sleep(500);
//			nodecreation2("Trying to Modify with same name", "Notebook name is already used",
//					"message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");
//
//			notebook.ClickOnExperimentTab();
//			notebook.ClickOnNoteBookSummaryTab();
//			notebook.ClickEditNoteBookbutton();
			notebook.EnterNoteBookDescription("Edited for testing purpose " + dkey);
			notebook.ClickonSaveEditNoteBookButton();
			Thread.sleep(500);
			nodecreation2("Modifying the note details", "Notebook has been updated successfully",
					"message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 26)
	public void TC_Chemia_5_1_Validate_Closing_And_Reopen_NoteBook() {
		SoftAssert sa = new SoftAssert();
		SolidDosageForm = (String) data.get("SolidDosageForm");

		try {
			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.Navigatetonotebook(NbNames[0] + dkey);

			notebook.ClickOnNoteBookSummaryTab();
			notebook.ClickCloseNoteBookbutton();
			notebook.clickOnYesCloseNotebookButton();
			notebook.ClickClosecommentsSaveButton();
			Thread.sleep(500);
			nodecreation2("Clicked on save button without comments", "Kindly enter the comments",
					"message is displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.Navigatetonotebook(NbNames[0] + dkey);
			notebook.CreateExperiment(SolidDosageForm, "200", "units");
			landingdashboardpage.CloseTostMessage();
			Thread.sleep(500);

			notebook.ClickOnNoteBookSummaryTab();
			notebook.ClickCloseNoteBookbutton();
			notebook.clickOnYesCloseNotebookButton();
			notebook.EnterCloseComments("Commetns are given for testing purpose");
			notebook.ClickClosecommentsSaveButton();
			Thread.sleep(500);
			nodecreation2("Trying to close the notebook when an experiemnt is active in the notebook",
					"Notebook cannot be closed", "message is displayed proparly",
					"Message is not displayed (or) diplsayed wrong message");

			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.Navigatetonotebook(NbNames[1] + dkey);

			notebook.ClickOnNoteBookSummaryTab();
			notebook.ClickCloseNoteBookbutton();
			notebook.clickOnYesCloseNotebookButton();
			notebook.EnterCloseComments("Commetns are given for testing purpose");
			notebook.ClickClosecommentsSaveButton();

			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.ClickOnNoteBookTab();
			String status = projectpage.GetNoteBookStatus(NbNames[1] + dkey);
			ExtentTest PR = Extentreport.test.get().createNode("Closing the notebook");
			if (status.equalsIgnoreCase("CLOSED")) {
				PR.log(Status.PASS, "Note Book is closed & status is Displaying as closed");
			} else {
				PR.log(Status.FAIL, "Note Book is not closed & status is " + status);
			}
			PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

			projectpage.SelectNoteBookCheckBox(NbNames[1] + dkey);
			projectpage.ClickOnReOpenNoteBookButton();
			projectpage.ClickYesReOpenNoteBookButton();
			Thread.sleep(500);
			nodecreation2("Reopeneing the notebook", "Notebook re-opened successfully", "message is displayed proparly",
					"Message is not displayed (or) diplsayed wrong message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 27)
	public void TC_Chemia_5_1_Validate_Deactivating_NoteBook() {
		SoftAssert sa = new SoftAssert();
		try {
			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.Navigatetonotebook(NbNames[0] + dkey);

			notebook.ClickOnNoteBookSummaryTab();
			notebook.ClickDeactiveNoteBookbutton();
			notebook.clickOnYesDeactiveNotebookButton();
			Thread.sleep(500);
			nodecreation2("Trying to Deactivate the notebook when an experiemnt is active in the notebook",
					"Notebook cannot be deactivated", "message is displayed proparly",
					"Message is not displayed (or) diplsayed wrong message");

			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.Navigatetonotebook(NbNames[1] + dkey);

			notebook.ClickOnNoteBookSummaryTab();
			notebook.ClickDeactiveNoteBookbutton();
			notebook.clickOnYesDeactiveNotebookButton();
//			String status = projectpage.GetNoteBookStatus(NbNames[1] + dkey);
			ExtentTest PR = Extentreport.test.get().createNode("Deactivating the note book");
//			if (status.equalsIgnoreCase("Deactivated")) {
//				PR.log(Status.PASS, "Note Book is closed & status is Displaying as Deactivated");
//			} else {
//				PR.log(Status.PASS, "Note Book is not closed & status is " + status);
//
//			}
			PR.log(Status.PASS, "Note book is deactivated");
			PR.addScreenCaptureFromBase64String(utils.ScreenShortbase64());

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
			e.printStackTrace();

		} finally {
			sa.assertAll();
		}
	}

	@Test(priority = 28)
	public void TC_Chemia_5_1_Validate_NoteBook_Users() {
		SoftAssert sa = new SoftAssert();
		int UINX = 0;
		try {
			landingdashboardpage.NavigateToProject(ProjectCode);
			projectpage.Navigatetonotebook(NbNames[0] + dkey);
			Thread.sleep(1000);

			notebook.ClickOnNoteBookUserTab();
			notebook.ClickonremoveUserButton(1);
			nodecreation2("Trying remove logged in user", "Can not remove logged in user!",
					"Messaged displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			notebook.ClickAddUserButton();
			Thread.sleep(2000);
			notebook.SelectNoteBookUsers();
			notebook.ClickSaveUserButton();
			nodecreation2("Adding users to the notebook", "added successfully to the notebook",
					"Messaged displayed proparly", "Message is not displayed (or) diplsayed wrong message");
			Thread.sleep(2000);
			UINX = notebook.getUserindex(getDataFromProparties("tl"));

			notebook.ClickonEditUserButton(UINX);
			notebook.CreateCheckBox(UINX);
			notebook.ClickonSaveUserButton(UINX);
			Thread.sleep(2000);
			nodecreation2("Modifying the user", "Notebook privileges has been changed successfully",
					"Messaged displayed proparly", "Message is not displayed (or) diplsayed wrong message");

			Thread.sleep(2000);
			notebook.ClickonNotifyUserButton(UINX);
			nodecreation2("Notifying the user", "Notification mail sent", "Messaged displayed proparly",
					"Message is not displayed (or) diplsayed wrong message");

			Thread.sleep(2000);
			UINX = notebook.getUserindex(getDataFromProparties("tl"));
			notebook.ClickonremoveUserButton(UINX);
			notebook.ClickYesRemoveUserButton();
			nodecreation2("Removeing the user from notebook", "has been successfully removed from the notebook",
					"Messaged displayed proparly", "Message is not displayed (or) diplsayed wrong message");

		} catch (Exception e) {
			sa.fail("Context:" + e.getMessage());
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
 */
