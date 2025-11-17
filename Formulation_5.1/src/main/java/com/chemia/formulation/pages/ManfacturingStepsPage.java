package com.chemia.formulation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class ManfacturingStepsPage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public ManfacturingStepsPage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	By DisableStepButton = By.xpath("//mat-icon[@id='disableIconId']");

	public void ClickDisableStepButton() {
		WebElement ele = eutils.waitForElementPresence(DisableStepButton, 15);
		JsUtils.doJsClick(ele);
	}

	By EnableStepButton = By.xpath("//mat-icon[@id='enableIconId']");

	public void ClickEnableStepButton() {
		WebElement ele = eutils.waitForElementPresence(EnableStepButton, 15);
		JsUtils.doJsClick(ele);
	}

	By AddStepButton = By.xpath("//mat-icon[@id='addStepIconId']");

	public void ClickAddStepButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(AddStepButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);
	}

	By StepNameFeild = By.xpath("//input[@id='mfgStepNamesId']");

	public void EnterStepName(String Step_Name) {
		WebElement ele = eutils.waitForElementPresence(StepNameFeild, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, Step_Name);
	}

	By SaveStepButton = By.xpath("//button[@id='mfgStepdataandSaveButtonId']");

	public void ClickonSaveStepButton() {
		WebElement ele = eutils.waitForElementPresence(SaveStepButton, 15);
		JsUtils.doJsClick(ele);
	}

	By StepNameDropDown = By.xpath("//p-select[@id='selectDeptmfgstepId']//chevrondownicon");

	public void ClickStepNameDropDown() {
		WebElement ele = eutils.waitForElementPresence(StepNameDropDown, 15);
		JsUtils.doJsClick(ele);
	}

	By searchStepNameFeild = By.xpath("//input[@role='searchbox']");
	By SelectStepName = By.xpath("//li[@role='option']");

	public void SelectStepFromDropDown(String Step_Name) throws Exception {

		ClickStepNameDropDown();
		Thread.sleep(1000);

		WebElement ele = eutils.waitForElementPresence(searchStepNameFeild, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, Step_Name);

		WebElement ele2 = eutils.waitForElementPresence(SelectStepName, 15);
		JsUtils.doJsClick(ele2);
		Thread.sleep(1000);

	}

	By AddObservationParameterButton = By.xpath("//button[@id='openParamBtnId']");

	public void CilckonAddObsPareButton() {
		WebElement ele = eutils.waitForElementPresence(AddObservationParameterButton, 15);
		JsUtils.doJsClick(ele);

	}

	By InseartObservationParameterButton = By.xpath("//button[@id='insertParamDialogBtnId']");

	public void CilckonInseartObsPareButton() {
		WebElement ele = eutils.waitForElementPresence(InseartObservationParameterButton, 15);
		JsUtils.doJsClick(ele);

	}

	By RemoveObservationParameterButton = By.xpath("//button[@id='removeDialogBtnId']");

	public void CilckonRemoveObsPareButton() {
		WebElement ele = eutils.waitForElementPresence(RemoveObservationParameterButton, 15);
		JsUtils.doJsClick(ele);

	}

	By SearchObsParameter = By.xpath("//input[@id='searchParamid']");

	public void SearchObservationParameter(String Observation_Parameter) throws Exception {
		WebElement ele = eutils.waitForElementPresence(SearchObsParameter, 5);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, Observation_Parameter);
		Thread.sleep(500);

	}

	By SaveObsvervationparameterButton = By.xpath("//button[@id='saveInsrtParmButonId']");

	public void ClickOnSaveParameterButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(SaveObsvervationparameterButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By AddProcedurebutton = By.xpath("//mat-icon[@id='addProcedureIconId']");

	public void ClickOnaddprocedurebutton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(AddProcedurebutton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By EditProcedurebutton = By.xpath("//mat-icon[@id='editProcedureIconId']");

	public void ClickOnEditprocedurebutton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(EditProcedurebutton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By AddObservationbutton = By.xpath("//mat-icon[@id='addObserIconId']");

	public void ClickOnaddObservationbutton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(AddObservationbutton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By EditObservationbutton = By.xpath("//mat-icon[@id='editObservATionIconId']");

	public void ClickOnEditObservationbutton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(EditObservationbutton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By ProcedureAndObservationSaveButton = By.xpath("//button[1][contains(@id,'save')]");

	public void ClickOnsaveProc_OR_obser_button() throws Exception {
		WebElement ele = eutils.waitForElementPresence(ProcedureAndObservationSaveButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By Checkboxonpopup = By.xpath("//mat-table[@id='mfgMethodsTable']//mat-row//mat-checkbox");

	public void SelectObservationparameter(int i) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//mat-table[@id='mfgMethodsParamTable']//mat-row[" + i + "]//mat-checkbox//div[3]"), 15);
		JsUtils.DoMouseHoverclick(ele);
	}

	By mandatorydropdown = By.xpath("//mat-row//mat-cell[5]//div[@role='button']");

	public void ClickOnMandatorydropdown() {
		WebElement ele = eutils.waitForElementPresence(mandatorydropdown, 15);
		JsUtils.doJsClick(ele);

	}

	By OptionN = By.xpath("//li[@role='option' and @aria-label='N']");

	public void SelectOptionN() {
		WebElement ele = eutils.waitForElementPresence(OptionN, 15);
		JsUtils.doJsClick(ele);

	}

	By OptionY = By.xpath("//li[@role='option' and @aria-label='Y']");

	public void SelectOptionY() {
		WebElement ele = eutils.waitForElementPresence(OptionY, 15);
		JsUtils.doJsClick(ele);

	}

	public void SelectParameterstoadd(String Observation_Parameter, int i) throws Exception {

		SearchObservationParameter(Observation_Parameter);
		SelectObservationparameter(i);
		ClickOnMandatorydropdown();
		SelectOptionN();

	}

	public String getparametercolumn(int i) {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[1]//td[3]"), 15);
		return ele.getText().trim();

	}

	public void SwitchtoframeAnddosendkeys(String text) {

		eutils.WaitfortheFrameandswitchtofram(By.xpath("//iframe[@id='editordataarea_ifr']"), 15);
		WebElement element = eutils.waitForElementPresence(By.xpath("//body[@id='tinymce']"), 15);
		eutils.DoSendkeys(element, text);
		eutils.doSwitchToDefaultContent();

	}

	public void AddProcedure(String text) throws Exception {
		ClickOnaddprocedurebutton();
		Thread.sleep(1000);
		SwitchtoframeAnddosendkeys(text);
		ClickOnsaveProc_OR_obser_button();

	}

	public void AddObservation(String text) throws Exception {
		ClickOnaddObservationbutton();
		Thread.sleep(1000);
		SwitchtoframeAnddosendkeys(text);
		ClickOnsaveProc_OR_obser_button();

	}

	public void editProcedure(String text) throws Exception {
		ClickOnEditprocedurebutton();
		Thread.sleep(1000);
		SwitchtoframeAnddosendkeys("\n" + text);
		ClickOnsaveProc_OR_obser_button();

	}

	public void EditObservation(String text) throws Exception {
		ClickOnEditObservationbutton();
		Thread.sleep(1000);
		SwitchtoframeAnddosendkeys("\n" + text);
		ClickOnsaveProc_OR_obser_button();

	}

	By StepExcelButton = By.xpath("//em[@mattooltip='Excel Template']");

	public void ClickStepExcelButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(StepExcelButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By SelectTemplateDropdown = By.xpath("//div[contains(text(),'Select Template')]/parent::div//chevrondownicon");

	public void ClickSelectTemplateDropdown() throws Exception {

		WebElement ele = eutils.waitForElementPresence(SelectTemplateDropdown, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By TemplateSaveButton = By.xpath("//button[contains(@id,'saveP')]");

	public void ClickSaveTemplateButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(TemplateSaveButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

//	public List<WebElement> templates = driver.findElements(By.xpath("//li[@role='option']//span"));

	public void selectTemplate(String ExceltemplateName) throws Exception {

		ClickStepExcelButton();
		ClickSelectTemplateDropdown();
		Thread.sleep(500);
		List<WebElement> templates = driver.findElements(By.xpath("//li[@role='option']//span"));
		for (WebElement template : templates) {
			String TemName = template.getText().trim();
			if (TemName.equals(ExceltemplateName)) {
				JsUtils.doJsClick(template);
				Thread.sleep(1000);
				break;
			}

		}

	}

	By ExcelPreviewButton = By.xpath("//mat-icon[@id='previewTemplate']");

	public void clickExcelPreviewButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(ExcelPreviewButton, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By ExcelRemoveButton = By.xpath("//mat-icon[@id='removeTemplate']");

	public void clickExcelRemoveButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(ExcelRemoveButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	public void removeExceltemplate() throws Exception {

		clickExcelRemoveButton();
		Thread.sleep(500);
		ClickRemoveYesButton();
	}

	By RemoveYesButton = By.xpath("//button[contains(@class,'accept')]");

	public void ClickRemoveYesButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(RemoveYesButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By Previewtemplatepopup = By.xpath("//span[contains(text(),'Preview Template')]");

	public boolean Previewtemplatepopup() {
		WebElement ele = eutils.waitForElementClickable(Previewtemplatepopup, 15);
		return eutils.isElementDisplayed(ele);
	}

	By PreviewtemplatepopupCloseButton = By.xpath("//span[text()='Preview Template']/parent::div//button");

	public void ClickPreviewtemplatepopupCloseButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(PreviewtemplatepopupCloseButton, 15);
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
 * 
 * 
 * 
 * 
 * 
 * 
 */
