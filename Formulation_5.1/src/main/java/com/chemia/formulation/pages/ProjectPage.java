package com.chemia.formulation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.ExtentReportListeners;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class ProjectPage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;
	private ExtentReportListeners ExtentReport;
	private LandingDashboardPage landingPageDashboard;

	public ProjectPage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);
		landingPageDashboard = new LandingDashboardPage(driver);

	}

	// Summary tab (Elements & Methods)
	By SummaryTab = By.xpath("//mat-icon[@role='img' and text()='feed']/ancestor::div[@role='tab']");

	public void ClickOnSummaryTab() throws Exception {
		WebElement ele = eutils.waitForElementVisible(SummaryTab, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By EditProjectButton = By.xpath("//button[@id='editsummary']");

	public void ClickOnEditProjButton() {
		WebElement ele = eutils.waitForElementPresence(EditProjectButton, 15);
		JsUtils.doJsClick(ele);

	}

	By CloseProjectButton = By.xpath("//button[@id='closeprojesummary']");

	public void ClickOnCloseProjButton() {
		WebElement ele = eutils.waitForElementPresence(CloseProjectButton, 15);
		JsUtils.doJsClick(ele);

	}

	By DeactiveProjectButton = By.xpath("//button[@id='deactivateprojectsumm']");

	public void ClickOnDeactiveProjButton() throws InterruptedException {
		WebElement ele = eutils.waitForElementPresence(DeactiveProjectButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By ReopenProjectButton = By.xpath("//button[@id='reopenProjectsumm']");

	public void ClickOnReOpenProjButton() throws InterruptedException {
		WebElement ele = eutils.waitForElementPresence(ReopenProjectButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By ReopenYesProjectButton = By.xpath("//button[@id='closeFdProjectprojsum']");

	public void ClickyesReOpenProjButton() throws InterruptedException {
		WebElement ele = eutils.waitForElementPresence(ReopenYesProjectButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By SaveProjectButton = By.xpath("//button[@id='saveprojsummary']");

	public void ClickOnSaveProjsummeryButton() {
		WebElement ele = eutils.waitForElementPresence(SaveProjectButton, 15);
		JsUtils.doJsClick(ele);

	}

	By CloseYesButton = By.xpath("//span[normalize-space(text())='Yes']");

	public void ClickOnCloseYesButton() {
		WebElement ele = eutils.waitForElementPresence(CloseYesButton, 15);
		JsUtils.doJsClick(ele);

	}

	By DeactiveYesButton = By.xpath("//span[normalize-space(text())='Yes']");

	public void ClickOnDeactiveYesButton() {
		WebElement ele = eutils.waitForElementPresence(DeactiveYesButton, 15);
		JsUtils.doJsClick(ele);

	}

	By projectNameFeild = By.xpath("//input[@formcontrolname='projName']");

	public void EnterProjectName(String projectName) {
		WebElement ele = eutils.waitForElementPresence(projectNameFeild, 15);
		eutils.DoSendkeys(ele, projectName);
	}

	By projectCodeFeild = By.xpath("//input[@formcontrolname='projectCode']");

	public void EnterProjectCode(String projectcode) {
		WebElement ele = eutils.waitForElementPresence(projectCodeFeild, 15);
		eutils.DoSendkeys(ele, projectcode);
	}

	By CustomerFeild = By.xpath("//input[@formcontrolname='customeorMarket']");

	public void EntercostmerName(String CostmerName) {
		WebElement ele = eutils.waitForElementPresence(CustomerFeild, 15);
		eutils.DoSendkeys(ele, CostmerName);
	}

	By DescriptionFeild = By.xpath("//textarea[@formcontrolname='description']");

	public void EnterDescription(String Desctiption) {
		WebElement ele = eutils.waitForElementPresence(DescriptionFeild, 15);
		eutils.DoSendkeys(ele, Desctiption);

	}

	By AddAttributButton = By.xpath("//mat-icon[@id='AddNewRowsumm']");

	public void ClickOnAddAttributButton() {
		WebElement ele = eutils.waitForElementPresence(AddAttributButton, 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickEditAttributButton(int i) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//td[6]//button[@id='editResulrParameterbtn']"), 15);
		JsUtils.doJsClick(ele);
	}

	public void RemoveAttribute(int i) {

		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[6]//button[@id='removeAttrbtn']"), 15);
		JsUtils.doJsClick(ele);

		WebElement ele2 = eutils.waitForElementPresence(By.xpath(
				"//span[contains(text(),'Remove Attribute')]/parent::div//following::div//button/span[contains(text(),'Yes')]"),
				5);
		JsUtils.doJsClick(ele2);
	}

	public void EnterAttributeName(String AttName, int i) {
		WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[1]/input"), 15);
		eutils.DoSendkeys(ele, AttName);

	}

	public void EnterAttributeValue(String AttValue, int i) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//td[3]/textarea[@formcontrolname='attributeValue']"), 15);
		eutils.DoSendkeys(ele, AttValue);

	}

	public void ClickSaveAttrButton(int i) throws Exception {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//td[6]/button[@id='SaveAttrbtn']/mat-icon"), 15);
		JsUtils.doJsClick(ele);

	}

	@FindBy(xpath = "//table[@id='attributetable']/tbody/tr")
	List<WebElement> attributeCount;

	public int getAttributeCount() {
		return attributeCount.size();
	}

	public void CreateAttribute(String AttName, String AttType, int i) throws Exception {

		ClickOnAddAttributButton();

		WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[2]//chevrondownicon"), 15);

		switch (AttType.toLowerCase()) {
		case "text":
			EnterAttributeName(AttName, i);
			JsUtils.doJsClick(ele);
			WebElement Text = eutils.waitForElementPresence(By.xpath("//li[@aria-label='TEXT']"), 15);
			JsUtils.doJsClick(Text);
			EnterAttributeValue("Text value", i);
			ClickSaveAttrButton(i);
			break;

		case "number":
			EnterAttributeName(AttName, i);
			JsUtils.doJsClick(ele);
			WebElement number = eutils.waitForElementPresence(By.xpath("//li[@aria-label='NUMBER']"), 15);
			JsUtils.doJsClick(number);
			EnterAttributeValue("123456", i);
			ClickSaveAttrButton(i);
			break;

		case "date":
			EnterAttributeName(AttName, i);
			JsUtils.doJsClick(ele);
			WebElement Date = eutils.waitForElementPresence(By.xpath("//li[@aria-label='DATE']"), 15);
			JsUtils.doJsClick(Date);
			SelectDateOnAttCalender(i);
			ClickSaveAttrButton(i);
			break;
		default:
			System.out.println("Not selected any attribute Type");
			break;
		}

	}

	public void SelectDateOnAttCalender(int i) {
		String date = ExtentReport.getTodaysDateTime().split("_")[0];

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody/tr[" + i + "]//td[3]//button[@type='button']/calendaricon"), 15);
		JsUtils.doJsClick(ele);

		WebElement ele2 = eutils.waitForElementPresence(
				By.xpath("//table[contains(@class,'p-datepicker')]//td[not(contains(@class,'month')) and @aria-label='"
						+ date + "']"),
				5);
		JsUtils.DoMouseHoverclick(ele2);

	}

	/*
	 * 
	 * 
	 */
	// User Tab (Elements & Methods)
	By UserTab = By.xpath("//mat-icon[@role='img' and text()='person']/ancestor::div[@role='tab']");

	public void ClickOnUserTab() throws Exception {
		WebElement ele = eutils.waitForElementVisible(UserTab, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By AddUserButton = By.xpath("//button[@id='addUserPopprojuser']");

	public void ClickOnAddUserButton() {
		WebElement ele = eutils.waitForElementPresence(AddUserButton, 15);
		JsUtils.doJsClick(ele);

	}

	By SelectRoleDropDown = By.xpath("//span[@aria-label='Select Role']/following::div/chevrondownicon");

	public void ClickOnSelectRoleDropdown() {
		WebElement ele = eutils.waitForElementPresence(SelectRoleDropDown, 15);
		JsUtils.doJsClick(ele);

	}

	By RoleSeacrhBox = By.xpath("//input[@type='text' and @role='searchbox']");

	public void EnterRole(String Role) {
		WebElement ele = eutils.waitForElementPresence(RoleSeacrhBox, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, Role);
	}

	By RoleOption = By.xpath("//li[@role='option']");

	public void ClickSelectedRole() {
		WebElement ele = eutils.waitForElementPresence(RoleOption, 15);
		JsUtils.doJsClick(ele);
	}

	public void selectRole(String Role) {
		ClickOnSelectRoleDropdown();
		EnterRole(Role);
		ClickSelectedRole();

	}

	By UserNameSearchBox = By.xpath("//input[@name='searchInput' and @placeholder='Search User']");

	public void EnterUserName(String UserName) {
		WebElement ele = eutils.waitForElementPresence(UserNameSearchBox, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, UserName);
	}

	@FindBy(xpath = "//input[@id='projuser' and @type='checkbox']")
	List<WebElement> searchUserCheckBox;

	By SearchdUserCheckBox = By.xpath("//input[@id='projuser' and @type='checkbox']");

	public void SelectUserCheckBox() {
		WebElement ele = eutils.waitForElementPresence(SearchdUserCheckBox, 15);
		JsUtils.doJsClick(ele);
	}

	public void SelectUserCheckboxs() {

		int count = searchUserCheckBox.size();

		for (int i = 1; i <= count; i++) {

			WebElement ele = eutils.waitForElementPresence(
					By.xpath("//div[@class='container']/div[" + i + "]//input[@id='projuser' and @type='checkbox']"),
					15);
			JsUtils.DoMouseHoverclick(ele);

		}
	}

	By SaveUserbutton = By.xpath("//button[@id='saveUser']");

	public void clickOnSaveUserbutton() throws InterruptedException {
		WebElement ele = eutils.waitForElementPresence(SaveUserbutton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);
	}

	public void AddUserToTheProject(String Role, String UserName) throws InterruptedException {
		Thread.sleep(500);
		ClickOnAddUserButton();
		Thread.sleep(500);
		selectRole(Role);
		Thread.sleep(500);
		EnterUserName(UserName);
		Thread.sleep(500);
		SelectUserCheckBox();
		Thread.sleep(500);
		clickOnSaveUserbutton();
	}

	public int GetRoleInderxInProjUserTab(String Role) {

		int j = 0;
		for (int i = 1; i <= 10; i++) {
			WebElement ele = eutils.waitForElementVisible(By.xpath("//tbody//tr[" + i + "]//td[4]"), 15);
			String Roll = ele.getText().trim();

			if (Roll.equalsIgnoreCase(Role)) {
				j = i;
				break;
			}

		}
		return j;

	}

	public void ClickRemoveProjectUserButton(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[5]/button[@id='removeUserproj']"), 15);
		JsUtils.doJsClick(ele);
	}

	@FindBy(xpath = "//tbody//tr[]//td[5]")
	List<WebElement> ProUserNames;

	public void GetUserIndex(String UserName) {
		int Pusers = ProUserNames.size();

		for (int i = 0; i <= Pusers - 1; i++) {
			WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[5]"), 15);
			ele.getText().trim();

		}

	}

	By RemoveUserYesButton = By.xpath(
			"//span[contains(text(),'Confirm User Removal')]/parent::div//following::div//button/span[contains(text(),'Yes')]");

	public void clickOnYesRemoveUserButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(RemoveUserYesButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	public void ClickNotifyProjectUserButton(int i) throws Exception {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[5]/button[@id='notifyUserproj']"), 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);
	}

	/*
	 * 
	 * 
	 */
	// Note Book Tab (Elements & Methods)

	By NoteBookTab = By.xpath("//mat-icon[@role='img' and text()='library_books']/ancestor::div[@role='tab']");

	public void ClickOnNoteBookTab() throws Exception {
		WebElement ele = eutils.waitForElementVisible(NoteBookTab, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By AddNewNoteBookButton = By.xpath("//button[@id='addNewNotebookbtn']");

	public void ClickOnAddNewNoteBookButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(AddNewNoteBookButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(2000);
	}

	By ReopenNoteBookButton = By.xpath("//button[@id='reopenNotebookbtn']");

	public void ClickOnReOpenNoteBookButton() {
		WebElement ele = eutils.waitForElementPresence(ReopenNoteBookButton, 15);
		JsUtils.doJsClick(ele);

	}

	public void CheckcheckBox(int i) {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//input[@type='checkbox']"), 15);
		JsUtils.doJsClick(ele);
	}

	public String GetNoteBookName(int i) {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[3]"), 15);
		return ele.getText().trim();

	}

	public String GetStatus(int i) {
		WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[6]"), 15);
		return ele.getText().trim();

	}

	By YesReOpenButton = By.xpath("//button/span[text()='Yes']");

	public void ClickYesReOpenNoteBookButton() {
		WebElement ele = eutils.waitForElementPresence(YesReOpenButton, 15);
		JsUtils.doJsClick(ele);

	}

	public void SelectNoteBook(String NoteBookName) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//h4[contains(text(),'" + NoteBookName + "')]//parent::div//img[@id='loadnbproj']"), 15);

		JsUtils.doJsClick(ele);
	}

	public String GetNoteBookStatus(String noteBookName) {
		String status = null;
		for (int i = 1; i <= 5; i++) {
			String NBname = GetNoteBookName(i);
			if (noteBookName.equalsIgnoreCase(NBname)) {
				status = GetStatus(i);
				break;
			}
		}
		return status;
	}

	public void SelectNoteBookCheckBox(String NbName) {

		for (int i = 1; i <= 5; i++) {
			String NBname = GetNoteBookName(i);
			if (NbName.equalsIgnoreCase(NBname)) {
				CheckcheckBox(i);
				break;
			}
		}

	}

	/*
	 * 
	 * 
	 */
	// Innovator Charater Tab (Elements & Methods)

	By InnovatorcharaterTab = By
			.xpath("//mat-icon[@role='img' and text()='insert_drive_file']/ancestor::div[@role='tab']");

	public void ClickOnInnovatorCharaterTab() throws InterruptedException {
		WebElement ele = eutils.waitForElementVisible(InnovatorcharaterTab, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(2000);

	}

	By AddSheetButton = By.xpath("//button[@id='loaddosageformbtn']");

	public void ClickOnAddSheetButton() {
		WebElement ele = eutils.waitForElementPresence(AddSheetButton, 15);
		JsUtils.doJsClick(ele);

	}

	By DosageFormDropdown = By.xpath("//button[@id='loaddosageformbtn']//parent::div//chevrondownicon");

	public void ClickOnDosageFormDropdown() {
		WebElement ele = eutils.waitForElementPresence(DosageFormDropdown, 15);
		JsUtils.doJsClick(ele);

	}

	By DosageFormSearchBar = By.xpath("//input[@role='searchbox']");
	By dosageform = By.xpath("//li[@role='option']");

	public void SelectDosageFormName(String DosageFormName) throws Exception {
		WebElement ele3 = eutils.waitForElementPresence(DosageFormDropdown, 15);
		JsUtils.doJsClick(ele3);
		Thread.sleep(500);
		WebElement ele = eutils.waitForElementPresence(DosageFormSearchBar, 15);
		eutils.DoSendkeys(ele, DosageFormName);
		Thread.sleep(500);
		WebElement ele2 = eutils.waitForElementPresence(dosageform, 15);
		JsUtils.doJsClick(ele2);

	}

	By SheetNameFeild = By.xpath("//input[@placeholder='Sheet Name']");

	public void EnterSheetName(String Sheet_Name) {
		WebElement ele = eutils.waitForElementPresence(SheetNameFeild, 15);
		eutils.DoSendkeys(ele, Sheet_Name);
	}

	public void ClickonSheet(String Sheet) {
		WebElement ele2 = eutils.waitForElementPresence(By.xpath("//span[contains(text(),'" + Sheet + "')]"), 15);
		JsUtils.doJsClick(ele2);

	}

	By InnovatorSaveButton = By.xpath("//button[@id='persistinnovcharsheetbtn']");

	public void ClickOnSaveInnovatorButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(InnovatorSaveButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By InnovatorCancelButton = By.xpath("//button[@id='canceleditInnovsheet']");

	public void ClickOnCancelInnovatorButton() {
		WebElement ele = eutils.waitForElementPresence(InnovatorCancelButton, 15);
		JsUtils.doJsClick(ele);

	}

	By InnovatorUploadButton = By.xpath("//button[@id='authenticationbtn']");

	public void ClickOnUploadlInnovatorButton() {
		WebElement ele = eutils.waitForElementPresence(InnovatorUploadButton, 15);
		JsUtils.doJsClick(ele);

	}

	By Uploadpath = By.xpath("//input[@type='file']");

	public void uplodInnovatorFile(String Path) {
		WebElement ele = eutils.waitForElementPresence(Uploadpath, 15);
		eutils.uploadfiles(ele, Path);
	}

	By SaveAttachmentButton = By.xpath("//button[@id='saveAttachmentbtn']");

	public void ClickOnSaveInnovatorAttachmentButton() {
		WebElement ele = eutils.waitForElementPresence(SaveAttachmentButton, 15);
		JsUtils.doJsClick(ele);

	}

	By ViewInnovatorFileButton = By.xpath("//button[@id='showdialoguebtn']");

	public void ClickOnViewInnovatorFileButton() {
		WebElement ele = eutils.waitForElementPresence(ViewInnovatorFileButton, 15);
		JsUtils.doJsClick(ele);

	}

	By EditInnovatorButton = By.xpath("//button[@id='editInnovatorCharSheetbtn']");

	public void ClickOnEditInnovatorButton() {
		WebElement ele = eutils.waitForElementPresence(EditInnovatorButton, 15);
		JsUtils.doJsClick(ele);

	}

	By PrintInnovatorButton = By.xpath("//button[@id='printInnovatorCharbtn']");

	public void ClickOnPrintInnovatorButton() {
		WebElement ele = eutils.waitForElementPresence(PrintInnovatorButton, 15);
		JsUtils.doJsClick(ele);

	}

	By InnovatorDateParameter = By.xpath("//th[contains(text(),'InnDtObsPar')]/parent::tr//td//input[1]");

	public void SelectDateOnInnovatorDateParameter() {
		String date = ExtentReport.getTodaysDateTime().split("_")[0];

		WebElement ele = eutils.waitForElementPresence(InnovatorDateParameter, 15);
		JsUtils.doJsClick(ele);

		WebElement ele2 = eutils.waitForElementPresence(
				By.xpath("//table[contains(@class,'p-datepicker')]//td[not(contains(@class,'month')) and @aria-label='"
						+ date + "']"),
				5);
		JsUtils.DoMouseHoverclick(ele2);

	}

	By DecimalUpperRange = By.xpath("//th[contains(text(),'InnDecObsPar2')]/parent::tr//td//input[1]");
	By DecimallowerRange = By.xpath("//th[contains(text(),'InnDecObsPar2')]/parent::tr//td//input[2]");

	public void EnterDecimalRangeInnovatorParameter(double upper, double lower) {

		WebElement ele = eutils.waitForElementPresence(DecimalUpperRange, 15);
		eutils.DoSendkeys(ele, String.valueOf(upper));

		WebElement ele2 = eutils.waitForElementPresence(DecimallowerRange, 15);
		eutils.DoSendkeys(ele2, String.valueOf(lower));

	}

	By IntegerUpperRange = By.xpath("//th[contains(text(),'InnIntObsPar2 ')]/parent::tr//td//input[1]");
	By IntegerlowerRange = By.xpath("//th[contains(text(),'InnIntObsPar2 ')]/parent::tr//td//input[2]");

	public void EnterIntegerRangeInnovatorParameter(int upper, int lower) {

		WebElement ele = eutils.waitForElementPresence(IntegerUpperRange, 15);
		eutils.DoSendkeys(ele, String.valueOf(upper));

		WebElement ele2 = eutils.waitForElementPresence(IntegerlowerRange, 15);
		eutils.DoSendkeys(ele2, String.valueOf(lower));

	}

	By DecimalParameter = By.xpath("//th[contains(text(),'InnDecObsPar')]/parent::tr//td/input");

	public void EnterDecimalInnovatorParameter(double Value) {

		WebElement ele = eutils.waitForElementPresence(DecimalParameter, 15);
		eutils.DoSendkeys(ele, String.valueOf(Value));

	}

	By IntegerParameter = By.xpath("//th[contains(text(),'InnIntObsPar')]/parent::tr/td/input");

	public void EnterIntegerInnovatorParameter(int Value) {

		WebElement ele = eutils.waitForElementPresence(IntegerParameter, 15);
		eutils.DoSendkeys(ele, String.valueOf(Value));

	}

	By textParameter = By.xpath("//th[contains(text(),'InnTeObsPar')]/parent::tr//td/input");

	public void EnterTextInnovatorParameter(String Value) {

		WebElement ele = eutils.waitForElementPresence(textParameter, 15);
		eutils.DoSendkeys(ele, Value);

	}

	/*
	 * 
	 * 
	 */
	// Milestone Tab (Elements & Methods)
	By MileStoneTab = By.xpath("//mat-icon[@role='img' and text()='flag']/ancestor::div[@role='tab']");

	public void ClickOnMileStoneTab() throws Exception {
		WebElement ele = eutils.waitForElementVisible(MileStoneTab, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By AddMileStoneButton = By.xpath("//mat-icon[@id='addmilestone']");

	public void ClickOnAddMilestoneButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(AddMileStoneButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By SaveMileStoneButton = By.xpath("//button[@id='saveMilestonedetails']");

	public void ClickOnSaveMilestoneButton() {
		WebElement ele = eutils.waitForElementPresence(SaveMileStoneButton, 15);
		JsUtils.doJsClick(ele);

	}

	By MileStoneStatus = By.xpath("//p-select[@id='statusdropdownlist']/span");

	public String getmilestonestatus() throws InterruptedException {
		Thread.sleep(500);
		WebElement ele = eutils.waitForElementPresence(MileStoneStatus, 15);
		return eutils.doGetAttributeValue(ele, "aria-label");

	}

	public void CheckMileStoneCheckBox(int i) {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody/tr[" + i + "]//td//mat-checkbox"), 15);
		JsUtils.DoMouseHoverclick(ele);

	}

	public String getMileStoneName(int i) {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody/tr[" + i + "]//td[3]"), 15);
		return ele.getText().trim();

	}

	public void ClickOnDeleteMilestoneButton(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody/tr[" + i + "]//td[11]/button[@id='removebuttonmile']"), 15);
		JsUtils.doJsClick(ele);

	}

	By YesRemoveMileStoneButton = By.xpath("//button[@id='savePredMfgMethodButonId']");

	public void ClickOnYesRemoveMilestoneButton() {
		WebElement ele = eutils.waitForElementPresence(YesRemoveMileStoneButton, 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickOnEditMilestoneButton(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody/tr[" + i + "]//td[11]/button[@id='editbuttonmile']"), 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickOnRemoveMilestoneButton(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody/tr[" + i + "]//td[11]/button[@id='removebuttonmile']"), 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickOnViewPredessorMilestoneButton(int i) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody/tr[" + i + "]//td[11]/button[@id='viewpredecessorbutton']"), 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickOnViewMilestoneFileButton(int i) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody/tr[" + i + "]//td[11]/button[@id='loadfilesbuttonmile']"), 15);
		JsUtils.doJsClick(ele);

	}

	By MilestoneNameFeild = By.xpath("//input[@id='MilestoneName']");

	public void EnterMileStoneName(String MileStoneName) {
		WebElement ele = eutils.waitForElementPresence(MilestoneNameFeild, 15);
		eutils.DoSendkeys(ele, MileStoneName);

	}

	By UserListdropdown = By.xpath("//p-select[@id='userdropdownlist']//chevrondownicon");

	public void ClickOnResponsiblePersonDropDown() throws InterruptedException {
		WebElement ele = eutils.waitForElementPresence(UserListdropdown, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By ResponsibleUser = By.xpath("//li[@id='userdropdownlist_0']");

	public void selectResponsibleUser() throws Exception {

		ClickOnResponsiblePersonDropDown();
		WebElement ele = eutils.waitForElementPresence(ResponsibleUser, 15);
		JsUtils.doJsClick(ele);

	}

	By MilestoneUploadButton = By.xpath("//button[@id='attachmentbtn']");

	public void ClickMileStoneUploadButton() {
		WebElement ele = eutils.waitForElementPresence(MilestoneUploadButton, 15);
		JsUtils.doJsClick(ele);

	}

	By UploadMilestone = By.xpath("//input[@id='fileInput']");

	public void UploadMileStonefile(String path) {
		WebElement ele = eutils.waitForElementPresence(UploadMilestone, 15);
		eutils.uploadfiles(ele, path);
	}

	By MilestoneUploadSaveButton = By.xpath("//button[@id='savefilesbtn']");

	public void ClickMileStoneUploadSaveButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(MilestoneUploadSaveButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By PlanedStartData = By.xpath("//input[@id='plannedstartdate']");

	public void EnterPlanedStartDate(String Date) {
		WebElement ele = eutils.waitForElementPresence(PlanedStartData, 15);
		eutils.DoSendkeys(ele, Date);

	}

	By PlanedEndData = By.xpath("//input[@id='plannedenddate']");

	public void EnterPlanedEndDate(String Date) {
		WebElement ele = eutils.waitForElementPresence(PlanedEndData, 15);
		eutils.DoSendkeys(ele, Date);

	}

	By ActualStatDate = By.xpath("//input[@id='actualstartdate']");

	public void EnterActualStartDate(String Date) {
		WebElement ele = eutils.waitForElementPresence(ActualStatDate, 15);
		eutils.DoSendkeys(ele, Date);

	}

	By ActualEndDate = By.xpath("//input[@id='actualenddate']");

	public void EnterActualEndDate(String Date) {
		WebElement ele = eutils.waitForElementPresence(ActualEndDate, 15);
		eutils.DoSendkeys(ele, Date);

	}

	/*
	 * 
	 * 
	 */
	// Experiment parameters Tab (Elements & Methods)
	By EXP_ParameterTab = By.xpath("//mat-icon[@role='img' and text()='list_alt']/ancestor::div[@role='tab']");

	public void ClickOnExp_ParameterTab() throws Exception {
		WebElement ele = eutils.waitForElementVisible(EXP_ParameterTab, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By AddExperimentParameterNutton = By.xpath("//mat-icon[@id='AddNewRowproj']");

	public void ClickOnAddExperimentParameterbutton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(AddExperimentParameterNutton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);
	}

	public void EnterParametercode(String ParamCode, int i) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//input[@formcontrolname='parameterCode']"), 15);
		eutils.DoSendkeys(ele, ParamCode);

	}

	public void EnterParameterName(String ParamName, int i) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//input[@formcontrolname='resultParameterName']"), 15);
		eutils.DoSendkeys(ele, ParamName);

	}

	public void SelectInputOrOutput(String option, int i) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//p-select[@formcontrolname='inputOutput']//chevrondownicon"), 15);

		JsUtils.doJsClick(ele);

		if (option.equalsIgnoreCase("OUTPUT")) {
			WebElement ele2 = eutils.waitForElementPresence(By.xpath("//li[@aria-label='OUTPUT']"), 15);
			JsUtils.doJsClick(ele2);

		} else {
			WebElement ele3 = eutils.waitForElementPresence(By.xpath("//li[@aria-label='INPUT']"), 15);
			JsUtils.doJsClick(ele3);
		}

	}

	public void SelectFormulaOrUserEnterd(String option, int i) {

		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//p-select[@formcontrolname='selectInputOption']//chevrondownicon"),
				15);

		JsUtils.doJsClick(ele);

		if (option.equalsIgnoreCase("FORMULA")) {
			WebElement ele2 = eutils.waitForElementPresence(By.xpath("//li[@aria-label='FORMULA']"), 15);
			JsUtils.doJsClick(ele2);

		} else {
			WebElement ele3 = eutils.waitForElementPresence(By.xpath("//li[@aria-label='USER ENTERED']"), 15);
			JsUtils.doJsClick(ele3);
		}

	}

	public void SelecttextOrNumber(String option, int i) {

		WebElement ele = eutils.waitForElementPresence(

				By.xpath("//tbody//tr[" + i + "]//p-select[@formcontrolname='resultType']//chevrondownicon"), 15);

		JsUtils.doJsClick(ele);

		if (option.equalsIgnoreCase("TEXT")) {
			WebElement ele2 = eutils.waitForElementPresence(By.xpath("//li[@aria-label='TEXT']"), 15);
			JsUtils.doJsClick(ele2);

		} else {
			WebElement ele3 = eutils.waitForElementPresence(By.xpath("//li[@aria-label='NUMBER']"), 15);
			JsUtils.doJsClick(ele3);
		}

	}

	public void EnterFormula(String Formula, int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//input[@formcontrolname='inputFormula']"), 15);
		eutils.DoSendkeys(ele, Formula);

	}

	public void EnterParameterdescription(String Desc, int i) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//input[@formcontrolname='resultParameterRemarks']"), 15);
		eutils.DoSendkeys(ele, Desc);

	}

	public void ClickOnSaveParameterButton(int i) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//td[9]/button[contains(@mattooltip,'Save')]"), 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickOnCancelParameterButton(int i) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//td[9]/button[contains(@mattooltip,'Cancel')]"), 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickOnEditParameterButton(int i) throws Exception {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//td[9]/button[contains(@mattooltip,'Edit')]"), 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	public void ClickOnRemoveParameterButton(int i) throws Exception {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//td[9]/button[contains(@mattooltip,'Delete')]"), 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By RemoveExpParameterYesButton = By.xpath(
			"//span[contains(text(),'Confirm File Removal')]/parent::div//following::div//button/span[contains(text(),'Yes')]");

	public void clickOnYesRemoveExpparaButton() {
		WebElement ele = eutils.waitForElementPresence(RemoveExpParameterYesButton, 15);
		JsUtils.doJsClick(ele);

	}

	@FindBy(xpath = "//tbody//tr//td[1]/mat-label")
	List<WebElement> expparcods;

	public int GetParameterIndex(String ParameterCode) {

		int j = 0;
		for (int i = 0; i <= expparcods.size() - 1; i++) {
			j = i + 1;

			WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + j + "]//td[1]/mat-label"), 15);
			String paramname = ele.getText().trim();

			if (ParameterCode.equalsIgnoreCase(paramname)) {
				System.out.println("Paramecode is displayed");
				break;

			}
		}
		return j;

	}

	public boolean getparametercodeStatus(String Parameter) {

		boolean par = false;

		for (int i = 0; i <= expparcods.size(); i++) {
			int j = i + 1;
			try {
				WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + j + "]//td[1]/mat-label"), 15);
				String paramname = ele.getText().trim();

				if (Parameter.equalsIgnoreCase(paramname)) {
					par = true;
					break;

				}
			} catch (Exception e) {

			}
		}
		return par;

	}

	/*
	 * 
	 * 
	 */
	// Attachments Tab (Elements & Methods)
	By AttachementTab = By.xpath("//mat-icon[@role='img' and text()='attachment']/ancestor::div[@role='tab']");

	public void ClickOnAttachmentTab() throws Exception {
		WebElement ele = eutils.waitForElementVisible(AttachementTab, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(4000);

	}

	By UploadFileButton = By.xpath("//button//span[contains(text(),'Upload')]");

	public void ClickOnUploadFileButton() throws InterruptedException {
		WebElement ele = eutils.waitForElementPresence(UploadFileButton, 15);
		JsUtils.doJsClick(ele);
		landingPageDashboard.waitForLoaderRemoval();
		Thread.sleep(1000);

	}

	By UploadInput = By.xpath("//input[@id='fileInput']");

	public void Uploadfile(String path) throws InterruptedException {
		WebElement ele = eutils.waitForElementPresence(UploadInput, 15);
		eutils.uploadfiles(ele, path);
		Thread.sleep(1000);
	}

	By NameFeild = By.xpath("//input[@id='inputtext']");

	public void EnterFileName(String FileName) throws InterruptedException {
		WebElement ele = eutils.waitForElementPresence(NameFeild, 15);
		eutils.DoSendkeys(ele, FileName);
		Thread.sleep(1000);
	}

	By FileDescriptionfeild = By.xpath("//textarea[@id='inputtext']");

	public void EnterFileDescription(String Description) {
		WebElement ele = eutils.waitForElementPresence(FileDescriptionfeild, 15);
		eutils.DoSendkeys(ele, Description);
	}

	By SaveFileButton = By.xpath("//button[@id='saveattachmentbtn']");

	public void ClickOnSaveFileButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(SaveFileButton, 15);
		JsUtils.doJsClick(ele);

	}

	By CancelFileButton = By.xpath("//button[@id='cancelattachmentbtn']");

	public void ClickOnCancelFileButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(SaveFileButton, 15);
		JsUtils.doJsClick(ele);

	}

	By ViewFileButton = By.xpath("//mat-icon[@id='showMaximizableDialogattach']");

	public void ClickOnViewFileButton(int i) throws Exception {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tr[" + i + "]//td[4]//mat-icon[@id='showMaximizableDialogattach']"), 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(2000);

	}

	By EditFileButton = By.xpath("//mat-icon[@id='editUploadFileDialogattach']");

	public void ClickOnEditFileButton(int i) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tr[" + i + "]//td[4]//mat-icon[@id='editUploadFileDialogattach']"), 15);
		JsUtils.doJsClick(ele);

	}

	By RemoveFileButton = By.xpath("//mat-icon[@id='removeAttach']");

	public void ClickOnRemoveFileButton(int i) {
		WebElement ele = eutils.waitForElementPresence(By.xpath("//tr[" + i + "]//td[4]//mat-icon[@id='removeAttach']"),
				15);
		JsUtils.doJsClick(ele);

	}

	By DownloadFileButton = By.xpath("//mat-icon[@id='downloadattach']");

	public void ClickOnDownloadFileButton(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tr[" + i + "]//td[4]//mat-icon[@id='downloadattach']"), 15);
		JsUtils.doJsClick(ele);

	}

	By RemoveFileYesButton = By.xpath(
			"//span[contains(text(),'Confirm File Removal')]/parent::div//following::div//button/span[contains(text(),'Yes')]");

	public void clickOnYesRemoveFileButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(RemoveFileYesButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1500);

	}

	By FilePopup = By.xpath("//div[@id='viewer']");

	public boolean Filepoup() throws InterruptedException {
		boolean ern = false;
		Thread.sleep(3000);
		WebElement ele = eutils.waitForElementPresence(FilePopup, 15);

		if (ele.isDisplayed()) {

			ern = true;
		}

		return ern;

	}

	public void filepopupclosebutton() {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//timesicon"), 15);
		JsUtils.doJsClick(ele);
	}

	@FindBy(xpath = "//tbody//tr")
	List<WebElement> attachments;

	public int getattachmentindex(String AttachmentName) {
		int j = 0;
		for (int i = 0; i <= attachments.size() - 1; i++) {
			j = i + 1;
			WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + j + "]//td[1]"), 15);
			String attname = ele.getText().trim();
			if (AttachmentName.equalsIgnoreCase(attname)) {
				break;
			}
		}
		return j;
	}

	public boolean GetAttachemntStatus(String AttachmentName) {
		int j = 0;
		boolean f = false;
		for (int i = 0; i <= attachments.size() - 1; i++) {
			j = i + 1;
			WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + j + "]//td[1]"), 15);
			String attname = ele.getText().trim();
			if (AttachmentName.equalsIgnoreCase(attname)) {
				f = true;
				break;
			}
		}
		return f;
	}

	public String getattachmentdescription(String AttachmentName) {
		int j = 0;
		String Attdesc = null;
		for (int i = 0; i <= attachments.size() - 1; i++) {
			j = i + 1;
			WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + j + "]//td[1]"), 15);
			String attname = ele.getText().trim();
			if (AttachmentName.equalsIgnoreCase(attname)) {
				WebElement ele2 = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + j + "]//td[2]"), 15);
				Attdesc = ele2.getText().trim();
				break;
			}
		}
		return Attdesc;
	}

	/*
	 * 
	 * 
	 */
	// note books

	public void Navigatetonotebook(String NBName) {
		WebElement ele = eutils
				.waitForElementVisible(By.xpath("//h4[contains(text(),'" + NBName + "')]/preceding-sibling::img"), 15);
		JsUtils.DoMouseHoverclick(ele);
		landingPageDashboard.waitForLoaderRemoval();

	}

	/*
	 * 
	 * 
	 */
	// audit Taril Tab (Elements & Methods)
	By AuditTrailTab = By.xpath("//mat-icon[@role='img' and text()='event_note']/ancestor::div[@role='tab']");

	public void ClickOnAuditTrailTab() {
		WebElement ele = eutils.waitForElementPresence(AuditTrailTab, 15);
		JsUtils.doJsClick(ele);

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
 */
