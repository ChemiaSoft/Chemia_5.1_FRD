package com.chemia.formulation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class NoteBookPages extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public NoteBookPages(WebDriver driver) {

		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	// New & edit Note Book page (Elements & Methods)

	By NoteBookNameFeild = By.xpath("//input[@formcontrolname='notebookName']");

	public void EnterNoteBookName(String NoteBook_Name) {
		WebElement ele = eutils.waitForElementPresence(NoteBookNameFeild, 15);
		JsUtils.scrollIntoView(ele);
//		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, NoteBook_Name);
	}

	public void ClearNoteBookName() throws Exception {
		WebElement ele = eutils.waitForElementPresence(NoteBookNameFeild, 15);
		eutils.DoClear(ele);
		Thread.sleep(500);
	}

	By NoteBookDescriptionFeild = By.xpath("//textarea[@formcontrolname='description']");

	public void EnterNoteBookDescription(String NoteBook_Description) {
		WebElement ele = eutils.waitForElementPresence(NoteBookDescriptionFeild, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, NoteBook_Description);
	}

	By NoteBookSaveButton = By.xpath("//button[@id='validateNotebook']");

	public void ClickSaveNoteBookbutton() throws InterruptedException {
		WebElement ele = eutils.waitForElementPresence(NoteBookSaveButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);
	}

	/*
	 * 
	 * 
	 * 
	 * 
	 */

	// Summary Tab( Elements & methods)

	By NoteBookSummaryTab = By.xpath("//mat-icon[@id='feed']");

	public void ClickOnNoteBookSummaryTab() throws Exception {
		WebElement ele = eutils.waitForElementPresence(NoteBookSummaryTab, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);
	}

	By EditNoteBookButton = By.xpath("//button[@id='sumeditNoteBookDetails']");

	public void ClickEditNoteBookbutton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(EditNoteBookButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);
	}

	By CloseNoteBookButton = By.xpath("//button[@id='summconfirmCloseNoteBook']");

	public void ClickCloseNoteBookbutton() {
		WebElement ele = eutils.waitForElementPresence(CloseNoteBookButton, 15);
		JsUtils.doJsClick(ele);
	}

	By DeactiveNoteBookButton = By.xpath("//button[@id='sumdeactivateNoteBook']");

	public void ClickDeactiveNoteBookbutton() {
		WebElement ele = eutils.waitForElementPresence(DeactiveNoteBookButton, 15);
		JsUtils.doJsClick(ele);
	}

	By CloseYesButton = By.xpath(
			"//span[contains(text(),'Confirm Close')]/parent::div//following::div//button/span[contains(text(),'Yes')]");

	public void clickOnYesCloseNotebookButton() {
		WebElement ele = eutils.waitForElementPresence(CloseYesButton, 15);
		JsUtils.doJsClick(ele);

	}

	By CloseCommentsFeild = By
			.xpath("//span[contains(text(),'Comments')]/parent::div//following::div//textarea[@inputid='textarea']");

	public void EnterCloseComments(String Close_Comments) {
		WebElement ele = eutils.waitForElementPresence(CloseCommentsFeild, 15);
		eutils.DoSendkeys(ele, Close_Comments);
	}

	By DeactiveYesButton = By.xpath(
			"//span[contains(text(),'Confirm Deactivate')]/parent::div//following::div//button/span[contains(text(),'Yes')]");

	public void clickOnYesDeactiveNotebookButton() {
		WebElement ele = eutils.waitForElementPresence(DeactiveYesButton, 15);
		JsUtils.doJsClick(ele);

	}

	By SaveCloseCommetsButton = By
			.xpath("//span[contains(text(),'Comments')]/parent::div//following::div/button[@id='closeNoteBook']");

	public void ClickClosecommentsSaveButton() {
		WebElement ele = eutils.waitForElementPresence(SaveCloseCommetsButton, 15);
		JsUtils.doJsClick(ele);
	}

	By EditNootBookSaveButton = By.xpath("//button[@id='saveNbDetailssum']");

	public void ClickonSaveEditNoteBookButton() {
		WebElement ele = eutils.waitForElementPresence(EditNootBookSaveButton, 15);
		JsUtils.doJsClick(ele);

	}

	/*
	 * 
	 * 
	 * 
	 */

	// User Tab( Elements & methods)
	By NoteBookuserTab = By.xpath("//mat-icon[@id='person']");

	public void ClickOnNoteBookUserTab() {
		WebElement ele = eutils.waitForElementPresence(NoteBookuserTab, 15);
		JsUtils.doJsClick(ele);
	}

	By AdduserButton = By.xpath("//button[@id='addUserPopbtn']");

	public void ClickAddUserButton() {
		WebElement ele = eutils.waitForElementPresence(AdduserButton, 15);
		JsUtils.doJsClick(ele);

	}

	By YesRemoveUserbutton = By.xpath("//button//span[text()='Yes']");

	public void ClickYesRemoveUserButton() {
		WebElement ele = eutils.waitForElementPresence(YesRemoveUserbutton, 15);
		JsUtils.doJsClick(ele);

	}

	@FindBy(xpath = "//tbody//tr//td[1]")
	List<WebElement> NoteBookusername;

	public int getUserindex(String UserName) {

		int j = 0;
		for (int i = 0; i <= NoteBookusername.size() - 1; i++) {
			
			j = i + 1;
			WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + j + "]//td[1]"), 15);
			String uname = ele.getText().trim();
			if (UserName.equalsIgnoreCase(uname)) {
				break;
			}

		}

		return j;

	}

	public void ClickonEditUserButton(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[12]/button[@id='editUserPrevuser']"), 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickonremoveUserButton(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[12]/button[@id='removeUserbtn']"), 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickonNotifyUserButton(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[12]/button[@id='notifyNbUserbtn']"), 15);
		JsUtils.doJsClick(ele);

	}

	public void ClickonSaveUserButton(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[12]/button[@id='saveuserbtn']"), 15);
		JsUtils.doJsClick(ele);

	}

	public void CreateCheckBox(int i) {

		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[3]/input[@type='checkbox']"), 15);
		JsUtils.doJsClick(ele);
	}

	public void EditCheckBox(int i) {

		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[4]/input[@type='checkbox']"), 15);
		JsUtils.doJsClick(ele);
	}

	public void ViewCheckBox(int i) {

		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[5]/input[@type='checkbox']"), 15);
		JsUtils.doJsClick(ele);
	}

	public void CloneCheckBox(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[6]/input[@type='checkbox']"), 15);
		JsUtils.doJsClick(ele);
	}

	public void VerifyCheckBox(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[7]/input[@type='checkbox']"), 15);
		JsUtils.doJsClick(ele);
	}

	public void ApproveCheckBox(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[8]/input[@type='checkbox']"), 15);
		JsUtils.doJsClick(ele);
	}

	public void unlockCheckBox(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[9]/input[@type='checkbox']"), 15);
		JsUtils.doJsClick(ele);
	}

	public void DeactiveCheckBox(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[10]/input[@type='checkbox']"), 15);
		JsUtils.doJsClick(ele);
	}

	public void preApprovalCheckBox(int i) {
		WebElement ele = eutils
				.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[11]/input[@type='checkbox']"), 15);
		JsUtils.doJsClick(ele);
	}

	@FindBy(xpath = "//mat-card/tr/div//input")
	List<WebElement> Notebookuserscheckboxes;

	public void SelectNoteBookUsers() {
		int NBusers = Notebookuserscheckboxes.size();
		for (int i = 0; i <= NBusers - 1; i++) {
			int j = i + 1;
			WebElement ele = eutils.waitForElementPresence(By.xpath("//mat-card/tr/div[" + j + "]//input"), 15);
			JsUtils.DoMouseHoverclick(ele);
		}

	}

	By SaveUserButton = By.xpath("//button[@id='saveUserDetailsuser']");

	public void ClickSaveUserButton() {
		WebElement ele = eutils.waitForElementPresence(SaveUserButton, 15);
		JsUtils.doJsClick(ele);

	}

	/*
	 * 
	 * 
	 * 
	 * 
	 * 
	 */

	// Experiment Tab( Elements & methods)
	By NoteBookExperimentTab = By.xpath("//mat-icon[@id='exp']");

	public void ClickOnExperimentTab() {
		WebElement ele = eutils.waitForElementPresence(NoteBookExperimentTab, 15);
		JsUtils.doJsClick(ele);
	}

	By ExpCodeSearchFeild = By.xpath("//input[@placeholder='Search Experiment Code']");

	public void EnterExperimentcode(String EXP_Code) {
		WebElement ele = eutils.waitForElementPresence(ExpCodeSearchFeild, 15);
		eutils.DoSendkeys(ele, EXP_Code);
	}

	By AddExpButton = By.xpath("//button[@id='addExperimentpopbtn']");

	public void ClickOnAddExpButton() {
		WebElement ele = eutils.waitForElementPresence(AddExpButton, 15);
		JsUtils.doJsClick(ele);
	}

	By EditExpButton = By.xpath("//button[@id='editExperimentbtn']");

	public void ClickOnEditExpButton() {
		WebElement ele = eutils.waitForElementPresence(EditExpButton, 15);
		JsUtils.doJsClick(ele);
	}

	By ViewExpButton = By.xpath("//button[@id='viewExperimentbtn']");

	public void ClickOnViewExpButton() {
		WebElement ele = eutils.waitForElementPresence(ViewExpButton, 15);
		JsUtils.doJsClick(ele);
	}

	By ExpEventsButton = By.xpath("//button[@id='viewEventsbtn']");

	public void ClickOnExpeVENTSButton() {
		WebElement ele = eutils.waitForElementPresence(ExpEventsButton, 15);
		JsUtils.doJsClick(ele);
	}

	By ExpHistoryButton = By.xpath("//button[@id='viewExperimentHistorybtn']");

	public void ClickOnExphistoryButton() {
		WebElement ele = eutils.waitForElementPresence(ExpHistoryButton, 15);
		JsUtils.doJsClick(ele);
	}

	By ExpHighlightButton = By.xpath("//button[@id='addHighlightExpbtn']");

	public void ClickOnExphigHlightButton() {
		WebElement ele = eutils.waitForElementPresence(ExpHighlightButton, 15);
		JsUtils.doJsClick(ele);
	}

	By FirstExpCheckBox = By.xpath("//tbody//tr[1]//td[1]//input");

	public void CheckExperimentCheckBox() {
		WebElement ele = eutils.waitForElementPresence(FirstExpCheckBox, 15);
		JsUtils.doJsClick(ele);
	}

	By ExperimentTypeDropdown = By.xpath("//*[@id='loadbatchdropdown']");

	public void ClickExperimentTypeDroDown() {
		WebElement ele = eutils.waitForElementPresence(ExperimentTypeDropdown, 15);
		JsUtils.doJsClick(ele);
	}

	By Manufacturing = By.xpath("//li[@role='option']/span[text()='Manufacturing']");

	public void SelectManfacturingType() {

		WebElement ele = eutils.waitForElementPresence(Manufacturing, 15);
		JsUtils.doJsClick(ele);

	}

	By DosageFormDropdown = By.xpath("//th[contains(text(),'Dosage Form')]/following::td[1]//span");

	public void ClickDosageFormDropdown() {
		WebElement ele = eutils.waitForElementPresence(DosageFormDropdown, 15);
		JsUtils.doJsClick(ele);
	}

	By DosageFormSearchBar = By.xpath("//input[@role='searchbox']");
	By SelectdosageForm = By.xpath("//li[@role='option']");

	public void SelectDosageForm(String DosageForm) {

		WebElement ele = eutils.waitForElementPresence(DosageFormSearchBar, 15);
		eutils.DoSendkeys(ele, DosageForm);

		WebElement ele2 = eutils.waitForElementPresence(SelectdosageForm, 15);
		JsUtils.doJsClick(ele2);
	}

	By BatchSizeFeild = By.xpath("//input[@inputmode='decimal']");

	public void EnterBatchSize(String Batch_Size) {
		WebElement ele = eutils.waitForElementPresence(BatchSizeFeild, 15);
		eutils.DoSendkeys(ele, Batch_Size);
	}

	By UOMDropDown = By.xpath("//input[@inputmode='decimal']/following::p-select/span");

	public void ClickUOMDropDown() {
		WebElement ele = eutils.waitForElementPresence(UOMDropDown, 15);
		JsUtils.doJsClick(ele);

	}

	public void SelectUOM(String UOM) {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//li[@aria-label='" + UOM + "']"), 15);
		JsUtils.doJsClick(ele);

	}

	public void EnterAim(String Aim) throws Exception {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='experimentcreatetextarea_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, Aim);
		eutils.doSwitchToDefaultContent();

	}

	By ExpSaveButton = By.xpath("//button[@id='createExperiment']");

	public void ClickSaveExpbutton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(ExpSaveButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	public void CreateExperiment(String DosageForm, String Batchsize, String UOM) throws Exception {

		ClickOnAddExpButton();
		Thread.sleep(1000);
		ClickExperimentTypeDroDown();
		Thread.sleep(500);
		SelectManfacturingType();
		Thread.sleep(500);
		ClickDosageFormDropdown();
		Thread.sleep(500);
		SelectDosageForm(DosageForm);
		Thread.sleep(500);
		EnterBatchSize(Batchsize);
		Thread.sleep(500);
		ClickUOMDropDown();
		Thread.sleep(500);
		SelectUOM(UOM);
		Thread.sleep(500);
		EnterAim("Aim enterd for testing purpose");
		Thread.sleep(500);
		ClickSaveExpbutton();

	}

	By ExperimentSearchFeild = By.xpath("//div[@class='experimentCodeFilter']/input");

	public void SearchExperimentCode(String ExperimentCode) throws InterruptedException {

		WebElement ele = eutils.waitForElementPresence(ExperimentSearchFeild, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, ExperimentCode);
		Thread.sleep(500);
	}

	By ExperimentCode = By.xpath("//tbody//tr[1]//td[3]/a");

	public String GetExperimentCode() {
		WebElement ele = eutils.waitForElementPresence(ExperimentCode, 15);
		return ele.getText().trim();
	}

	By ExperimentStatus = By.xpath("//tbody//tr[1]//td[8]");

	public String GetExperimentStatus() {

		WebElement ele = eutils.waitForElementPresence(ExperimentStatus, 15);
		return ele.getText().trim();

	}

	public void NavigateToExperimentEditor(String ExperimentCode) throws Exception {

		SearchExperimentCode(ExperimentCode);
		CheckExperimentCheckBox();
		ClickOnEditExpButton();

	}

	public void NavigateToExperimentViewer(String ExperimentCode) throws Exception {

		SearchExperimentCode(ExperimentCode);
		CheckExperimentCheckBox();
		ClickOnViewExpButton();

	}

	public String getExperimentStatus(String ExperimentCode) throws Exception {

		SearchExperimentCode(ExperimentCode);

		String status = GetExperimentStatus();

		return status;

	}

	/*
	 * 
	 * 
	 * 
	 * 
	 * 
	 */

	// Audit trail Tab( Elements & methods)
	By NoteBookAuditTrailTab = By.xpath("//mat-icon[@id='event_note']");

}
