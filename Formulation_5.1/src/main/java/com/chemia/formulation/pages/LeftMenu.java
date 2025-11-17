package com.chemia.formulation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class LeftMenu extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public LeftMenu(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	// Left Menu
	By LeftMenu = By.xpath("//a[@id='sidebar-toggle']/em");

	public void ClickOnLeftMenu() {
		WebElement ele = eutils.waitForElementClickable(LeftMenu, 15);
		JsUtils.doJsClick(ele);
	}

	/*
	 * 
	 * 
	 * 
	 */

	/** Master Data Management on left menu **/

	// Master Data Management on left menu
	By Master_Data_Management = By.xpath("//span[contains(text(),'Master Data')]");

	public void ClickOnMaster_Data_Management() {
		WebElement ele = eutils.waitForElementClickable(Master_Data_Management, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	// Dosage Form / Process Group
	By DosageForm = By.xpath("//a[@id='subMenuId']//span[contains(text(),'Dosage')]");

	public void ClickOnDosage_Form() {
		WebElement ele = eutils.waitForElementClickable(DosageForm, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToDosageFormPage() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnMaster_Data_Management();
			ClickOnDosage_Form();
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Not Navigated to dosage Form Page");
		}

	}

	// Observation Parameters
	By Observation_Parameters = By.xpath("//a[@id='subMenuId']//span[contains(text(),'Observation')]");

	public void ClickOnObservation_Parameters() {
		WebElement ele = eutils.waitForElementClickable(Observation_Parameters, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToObservationParametersPage() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnMaster_Data_Management();
			ClickOnObservation_Parameters();
			Thread.sleep(2000);
		} catch (Exception e) {
			throw new Exception("Not Navigated to Observation Parameters Page");
		}

	}

	// Innovator Parameters
	By Innovator_Parameters = By.xpath("//a[@id='subMenuId']//span[contains(text(),'Innovator')]");

	public void ClickOnInnovator_Parameters() {
		WebElement ele = eutils.waitForElementClickable(Innovator_Parameters, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToInnovatorParameterPage() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnMaster_Data_Management();
			ClickOnInnovator_Parameters();
			Thread.sleep(2000);
		} catch (Exception e) {
			throw new Exception("Not Navigated to Innovator Parameter Page");
		}

	}

	// Manufacturing Steps
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Manufacturing Steps')]")
	private WebElement Manufacturing_Steps;

	public void ClickOnManufacturing_Steps() {
		WebElement ele = eutils.waitForElementClickable(Manufacturing_Steps, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToManufacturingStepsPage() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnMaster_Data_Management();
			ClickOnManufacturing_Steps();
			Thread.sleep(2000);
		} catch (Exception e) {
			throw new Exception("Not Navigated to Innovator Parameter Page");
		}

	}

	// Embedded Excel Template
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Excel')]")
	private WebElement Embedded_Excel_Template;

	public void ClickOnEmbedded_Excel_Template() {
		WebElement ele = eutils.waitForElementClickable(Embedded_Excel_Template, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToEmbeddedExcelTemplatePage() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnMaster_Data_Management();
			ClickOnEmbedded_Excel_Template();
			Thread.sleep(2000);
		} catch (Exception e) {
			throw new Exception("Not Navigated to Embedded Excel Template Page");
		}

	}

	// MFG. / Processing Method
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Method')]")
	private WebElement ManfacturingMethod;

	public void ClickOnManfacturingMethod() {
		WebElement ele = eutils.waitForElementClickable(ManfacturingMethod, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToManfacturingMethodPage() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnMaster_Data_Management();
			ClickOnManfacturingMethod();
			Thread.sleep(2000);
		} catch (Exception e) {
			throw new Exception("Not Navigated to Manfacturing Methods Page");
		}

	}

	/** Report Menu tab on left menu **/

	// Report Menu on Left Menu
	@FindBy(xpath = "//span[contains(text(),'Report Menu')]")
	private WebElement Report_Menu;

	public void ClickOnReportMenu() {
		WebElement ele = eutils.waitForElementClickable(Report_Menu, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	// Project Report
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Project Report')]")
	private WebElement Project_Report;

	public void ClickOnProjectReport() {
		WebElement ele = eutils.waitForElementClickable(Project_Report, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToProjectReport() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnReportMenu();
			ClickOnProjectReport();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Manfacturing Methods Page");
		}

	}

	// Delayed Approval
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Delayed Approval')]")
	private WebElement Delayed_Approval;

	public void ClickOnDelayedApproval() {
		WebElement ele = eutils.waitForElementClickable(Delayed_Approval, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToDelayedApproval() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnReportMenu();
			ClickOnDelayedApproval();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Delayed Approval Page");
		}

	}

	// Delayed Submission
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Delayed Submission')]")
	private WebElement Delayed_Submission;

	public void ClickOnDelayedSubmission() {
		WebElement ele = eutils.waitForElementClickable(Delayed_Submission, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToDelayedSubmission() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnReportMenu();
			ClickOnDelayedSubmission();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Delayed Submission Page");
		}

	}

	// Inactive Experiments
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Inactive Experiments')]")
	private WebElement Inactive_Experiments;

	public void ClickOnInactiveExperiments() {
		WebElement ele = eutils.waitForElementClickable(Inactive_Experiments, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToInactiveExperiments() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnReportMenu();
			ClickOnInactiveExperiments();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Inactive Experiments Page");
		}

	}

	/*
	 * 
	 * 
	 * 
	 * 
	 */

	/** Experiment Menu tab on left menu **/

	// Experiment Menu on Left Menu
	@FindBy(xpath = "//span[contains(text(),'Experiment Menu')]")
	private WebElement Experiment_Menu;

	public void ClickOnExperimentMenu() {
		WebElement ele = eutils.waitForElementClickable(Experiment_Menu, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	// Reassign Reviewer
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Reassign Reviewer')]")
	private WebElement Reassign_Reviewer;

	public void ClickOnReassignReviewer() {
		WebElement ele = eutils.waitForElementClickable(Reassign_Reviewer, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToReassignReviewer() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnExperimentMenu();
			ClickOnReassignReviewer();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Reassign Reviewer Page");
		}

	}

	// Pending for Review/Verification
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Review/Verification')]")
	private WebElement Pending_for_Review_Verification;

	public void ClickOnPendingForReview_Verification() {
		WebElement ele = eutils.waitForElementClickable(Pending_for_Review_Verification, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToPendingForReview_Verification() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnExperimentMenu();
			ClickOnPendingForReview_Verification();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Pending For Review/Verification Page");
		}

	}

	// Experiment Pre-Approval
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Pre-Approval')]")
	private WebElement Experiment_PreApproval;

	public void ClickOnExperimentPreApproval() {
		WebElement ele = eutils.waitForElementClickable(Experiment_PreApproval, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToExperimentPreApproval() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnExperimentMenu();
			ClickOnExperimentPreApproval();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Experiment Pre-Approval Page");
		}

	}

	// Unlock Request
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Unlock Request')]")
	private WebElement Unlock_Request;

	public void ClickOnUnlockRequest() {
		WebElement ele = eutils.waitForElementClickable(Unlock_Request, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToUnlockRequest() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnExperimentMenu();
			ClickOnUnlockRequest();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Unlock Request Page");
		}

	}

	// On Going Experiments
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'On Going')]")
	private WebElement On_Going_Experiments;

	public void ClickOn_OnGoingExperiments() {
		WebElement ele = eutils.waitForElementClickable(On_Going_Experiments, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToOnGoingExperiments() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnExperimentMenu();
			ClickOn_OnGoingExperiments();
		} catch (Exception e) {
			throw new Exception("Not Navigated to On-Going Experiments Page");
		}

	}

	// Submitted Experiments
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Submitted Experiments')]")
	private WebElement Submitted_Experiments;

	public void ClickOnSubmittedExperiments() {
		WebElement ele = eutils.waitForElementClickable(Submitted_Experiments, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToSubmittedExperiments() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnExperimentMenu();
			ClickOnSubmittedExperiments();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Submitted Experiments Page");
		}

	}

	// Review Comments
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Review Comments')]")
	private WebElement Review_Comments;

	public void ClickOnReviewComments() {
		WebElement ele = eutils.waitForElementClickable(Review_Comments, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToReviewComments() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnExperimentMenu();
			ClickOnReviewComments();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Review Comments Page");
		}

	}

	// Verified Experiments
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Verified Experiments')]")
	private WebElement Verified_Experiments;

	public void ClickOnVerifiedExperiments() {
		WebElement ele = eutils.waitForElementClickable(Verified_Experiments, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToVerifiedExperiments() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnExperimentMenu();
			ClickOnVerifiedExperiments();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Verified Experiments Page");
		}

	}
	/*
	 * 
	 * 
	 * 
	 * 
	 */

	/** Look up tab on left menu **/

	// Experiment Menu on Left Menu
	@FindBy(xpath = "//span[contains(text(),'Lookup')]")
	private WebElement lookup;

	public void ClickOnLookup() {
		WebElement ele = eutils.waitForElementClickable(lookup, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	// Lookup Data
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'LookupData')]")
	private WebElement LookupData;

	public void ClickOnLookupData() {
		WebElement ele = eutils.waitForElementClickable(LookupData, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToLookupData() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnLookup();
			ClickOnLookupData();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Lookup Data Page");
		}

	}

	/*
	 * 
	 * 
	 * 
	 */

	/** ATR tab on left menu **/

	// ATR on Left Menu
	@FindBy(xpath = "//span[contains(text(),'ATR')]")
	private WebElement ATR;

	public void ClickOnATR() {
		WebElement ele = eutils.waitForElementClickable(ATR, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	// Teams
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Teams')]")
	private WebElement Teams;

	public void ClickOnTeams() {
		WebElement ele = eutils.waitForElementClickable(Teams, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToTeams() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnATR();
			ClickOnTeams();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Lookup Data Page");
		}

	}

	// Team ATRs
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Team ATRs')]")
	private WebElement Team_ATRs;

	public void ClickOnTeamATRs() {
		WebElement ele = eutils.waitForElementClickable(Team_ATRs, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToTeamATRs() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnATR();
			ClickOnTeamATRs();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Lookup Data Page");
		}

	}
	/*
	 * 
	 * 
	 * 
	 * 
	 */

	/** ATR Menu tab on left menu **/

	// ATR Menu on Left Menu
	@FindBy(xpath = "//span[contains(text(),'ATR')]")
	private WebElement ATR_Menu;

	public void ClickOnATRMenu() {
		WebElement ele = eutils.waitForElementClickable(ATR_Menu, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	// Re-Assign Reviewer on ATR menu
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Teams')]")
	private WebElement ATR_Re_Assign_Reviewer;

	public void ClickOnATRReAssignReviewer() {
		WebElement ele = eutils.waitForElementClickable(ATR_Re_Assign_Reviewer, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToATRReAssignReviewer() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnATRMenu();
			ClickOnATRReAssignReviewer();
		} catch (Exception e) {
			throw new Exception("Not Navigated to ATR Re-Assign Reviewer Page");
		}

	}

	// ATR pending for Submission
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'ATR pending for Submission')]")
	private WebElement ATR_pending_For_Submission;

	public void ClickOnATRpendingForSubmission() {
		WebElement ele = eutils.waitForElementClickable(ATR_pending_For_Submission, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToATRpendingForSubmission() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnATRMenu();
			ClickOnATRpendingForSubmission();
		} catch (Exception e) {
			throw new Exception("Not Navigated to ATR pending For Submission Page");
		}

	}

	// Project ATRs
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Project ATRs')]")
	private WebElement Project_ATRs;

	public void ClickOnProjectATRs() {
		WebElement ele = eutils.waitForElementClickable(Project_ATRs, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToProjectATRs() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnATRMenu();
			ClickOnProjectATRs();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Project ATRs Page");
		}

	}

	// My ATRs
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'My ATRs')]")
	private WebElement My_ATRs;

	public void ClickOnMyATRs() {
		WebElement ele = eutils.waitForElementClickable(My_ATRs, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToMyATRs() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnATRMenu();
			ClickOnMyATRs();
		} catch (Exception e) {
			throw new Exception("Not Navigated to My ATRs Page");
		}

	}

	// Pending Clarifications
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Pending Clarifications')]")
	private WebElement Pending_Clarifications;

	public void ClickOnPendingClarifications() {
		WebElement ele = eutils.waitForElementClickable(ATR_pending_For_Submission, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToPendingClarifications() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnATRMenu();
			ClickOnPendingClarifications();
		} catch (Exception e) {
			throw new Exception("Not Navigated to A Pending Clarifications Page");
		}

	}

	// Submitted ATRs
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Submitted ATRs')]")
	private WebElement Submitted_ATRs;

	public void ClickOnSubmittedATRs() {
		WebElement ele = eutils.waitForElementClickable(Submitted_ATRs, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToSubmittedATRs() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnATRMenu();
			ClickOnSubmittedATRs();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Submitted ATR Page");
		}

	}

	// PRE-APPROVAL on QA
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'PRE-APPROVAL')]")
	private WebElement PRE_APPROVAL;

	public void ClickOnPreApproval() {
		WebElement ele = eutils.waitForElementClickable(PRE_APPROVAL, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToPreApproavl() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnATRMenu();
			ClickOnPreApproval();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Pre Approval Page");
		}

	}

	/*
	 * 
	 * 
	 * 
	 */

	/** Project Menu tab on left menu **/

	// Project Menu on Left Menu
	@FindBy(xpath = "//span[contains(text(),'Project Menu')]")
	private WebElement Project_Menu;

	public void ClickOnProjectMenu() {
		WebElement ele = eutils.waitForElementClickable(Project_Menu, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	// Closed Project
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'Closed Project')]")
	private WebElement Closed_Project;

	public void ClickOnClosedProject() {
		WebElement ele = eutils.waitForElementClickable(Closed_Project, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToClosedProject() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnProjectMenu();
			ClickOnClosedProject();
		} catch (Exception e) {
			throw new Exception("Not Navigated to Closed Project Page");
		}

	}

	/*
	 * 
	 * 
	 * 
	 */

	/** Configuration on Left Menu **/

	// Configuration on Left Menu
	@FindBy(xpath = "//span[contains(text(),'Configuration')]")
	private WebElement ConfigurationQA;

	public void ClickOnConfiguration() {
		WebElement ele = eutils.waitForElementClickable(ConfigurationQA, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	// FD Settings
	@FindBy(xpath = "//a[@id='subMenuId']//span[contains(text(),'FD Settings')]")
	private WebElement FD_Settings;

	public void ClickOnFDSettings() {
		WebElement ele = eutils.waitForElementClickable(FD_Settings, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToFDSettingspage() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnConfiguration();
			ClickOnFDSettings();
			Thread.sleep(2000);
		} catch (Exception e) {
			throw new Exception("Not Navigated to FD Settings Page");
		}

	}

	/*
	 * 
	 * 
	 * 
	 */

	/** Audit Trail on Left Menu **/

	// Audit Trail on Left Menu
	@FindBy(xpath = "//span[contains(text(),'Audit Trail')]")
	private WebElement Audit_Trail;

	public void ClickOnAuditTrail() {
		WebElement ele = eutils.waitForElementClickable(Audit_Trail, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	// Configuration Events
	@FindBy(xpath = "//span[contains(text(),'Configuration Events')]")
	private WebElement Configuration_Events;

	public void ClickOnConfigurationEvents() {
		WebElement ele = eutils.waitForElementClickable(Configuration_Events, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	public void NavigateToAuditTrailPage() throws Exception {

		try {
			ClickOnLeftMenu();
			ClickOnAuditTrail();
			ClickOnConfigurationEvents();
		} catch (Exception e) {
			throw new Exception("Not Navigated to QA Events Page");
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
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 */
