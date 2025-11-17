package com.chemia.formulation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class ManfacturingMethodsPage extends BasePage {
	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public ManfacturingMethodsPage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	// Manfacturing methods page

	By AddMethodButton = By.xpath("//mat-icon[@id='opendialogmfgmethod']");

	public void clickaddmethodbutton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(AddMethodButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1500);

	}

	By DosageFormDropDown = By.xpath("//*[@id='selectDeptmfgmethodid']//div/chevrondownicon");

	public void clickDosageFormDropdown() {
		WebElement ele = eutils.waitForElementPresence(DosageFormDropDown, 15);
		JsUtils.doJsClick(ele);

	}

	By StepsButton = By.xpath("//button[@id='stepBtnid']");

	public void clickOnStepsButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(StepsButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	public String GetMethodNamecolumn(int i) {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[4]"), 15);
		return ele.getText().trim();

	}

	public String GetActivecolumn(int i) {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[5]"), 15);
		return ele.getText().trim();

	}

	public void SelectMethodCheckBox(int i) {
		WebElement ele = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[1]//mat-checkbox"), 15);
		JsUtils.DoMouseHoverclick(ele);
	}

	public void clickonDisbaleButton(int i) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//td[6]//mat-slide-toggle[@title='Disable']//button"), 15);
		JsUtils.DoMouseHoverclick(ele);

	}

	public void clickonEnableButton(int i) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//tbody//tr[" + i + "]//td[6]//mat-slide-toggle[@title='Enable']//button"), 15);
		JsUtils.DoMouseHoverclick(ele);

	}

	By DosageFormSearchBar = By.xpath("//input[@aria-owns='selectDeptmfgmethodid_list']");
	By SearchedDosageForm = By.xpath("//li[@role='option']//span");

	public void SelectDosageFormOnpage(String DosageFormName) throws Exception {

		clickDosageFormDropdown();
		Thread.sleep(1000);
		WebElement ele = eutils.waitForElementPresence(DosageFormSearchBar, 15);
		eutils.DoSendkeys(ele, DosageFormName);
		Thread.sleep(500);
		WebElement ele2 = eutils.waitForElementPresence(SearchedDosageForm, 15);
		JsUtils.doJsClick(ele2);
		Thread.sleep(1000);

	}

	By PopupDosageFormDropDown = By.xpath("//p-select[@id='dosagedropdownFormId']/span");

	public void clickDosageFormDropdownpopup() throws Exception {
		WebElement ele = eutils.waitForElementPresence(PopupDosageFormDropDown, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By MethodNameFeild = By.xpath("//input[@id='mfgMethodNamesId']");

	public void EnterMethodName(String Name) {
		WebElement ele = eutils.waitForElementClickable(MethodNameFeild, 15);
		eutils.DoSendkeys(ele, Name);

	}

	By SaveMethodButton = By.xpath("//button[@id='saveMfgMethodIds']");

	public void clickOnSaveMethodButton() throws Exception {
		WebElement ele = eutils.waitForElementClickable(SaveMethodButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	public void selectdosageform(String DosageFormName) throws Exception {

		List<WebElement> DosageForms = driver.findElements(By.xpath("//li[@role='option']//span"));
		for (WebElement DosageForm : DosageForms) {
			String dosageform = DosageForm.getText().trim();
			if (dosageform.equals(DosageFormName)) {
				Thread.sleep(1000);
				JsUtils.doJsClick(DosageForm);

				break;
			}

		}

	}

	public boolean CheckMethodCreated(String FormType, String MethodName) throws Exception {

		SelectDosageFormOnpage(FormType);
		String Method_Name = GetMethodNamecolumn(1);
		if (Method_Name.equals(Method_Name)) {
			return true;
		}
		return false;
	}

	public void CreateMethod(String FormType, String MethodName) throws Exception {
		clickaddmethodbutton();
		clickDosageFormDropdownpopup();
		selectdosageform(FormType);
		EnterMethodName(MethodName);
		clickOnSaveMethodButton();

	}

	/*
	 * 
	 * 
	 * 
	 */
	// Added staeps page

	By AddMFGStepButtonpopup = By.xpath("//button[@id='addPrednBtnId']");

	public void clickOnAddMFGStepButton() throws Exception {
		WebElement ele = eutils.waitForElementClickable(AddMFGStepButtonpopup, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By StepSearchBarpopup = By.xpath("//input[@id='searchParamId']");

	public void SearchStepNameInPopup() {
		WebElement ele = eutils.waitForElementClickable(StepSearchBarpopup, 15);
		JsUtils.doJsClick(ele);

	}

	By RemoveStepButtonOnpopupo = By.xpath("//button[@id='removeStepBtnId']");

	public void ClickOnRemoveStepButton() {
		WebElement ele = eutils.waitForElementClickable(RemoveStepButtonOnpopupo, 15);
		JsUtils.doJsClick(ele);

	}

	By InseartStepButtonOnpopupo = By.xpath("//button[@id='insertPredBtnId']");

	public void ClickOnInseartStepButton() {
		WebElement ele = eutils.waitForElementClickable(InseartStepButtonOnpopupo, 15);
		JsUtils.doJsClick(ele);

	}

	public String GetStapName(int i) {

		WebElement ele = eutils.waitForElementClickable(
				driver.findElement(By.xpath("//mat-row[@id='dispColPaginationId'][" + i + "]//mat-cell[3]")), 15);
		return ele.getText().trim();

	}

//	By StepCheckBoxOnpopup = By.xpath("//mat-row[@id='dispColPaginationId']//mat-cell[1]/mat-checkbox//input");

	public void CheckStepNamecheckboxonpoup(int i) throws Exception {

		WebElement ele = eutils.waitForElementClickable(
				driver.findElement(By.xpath("//mat-table[@id='mfgMethodsTable']//mat-row[" + i + "]//mat-cell[1]")),
				15);
		JsUtils.DoMouseHoverclick(ele);
		Thread.sleep(1000);
	}

	By RemoveYesButton = By.xpath("//button[@id='saveRemoveStepButonId']");

	public void ClickYesRemoveButton() throws Exception {

		WebElement ele = eutils.waitForElementClickable(RemoveYesButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);
	}

	By DisableYesButton = By.xpath("//button[@id='enaDisaSavemfgmthButonId']");

	public void ClickYesDisableButton() throws Exception {

		WebElement ele = eutils.waitForElementClickable(DisableYesButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);
	}

	/*
	 * 
	 * 
	 */
	// Steps Popup

	By SaveStepButton = By.xpath("//button[@id='saveInsertButtonId']");

	public void ClickOnSaveStepButton() {
		WebElement ele = eutils.waitForElementClickable(SaveStepButton, 15);
		JsUtils.doJsClick(ele);

	}

	public String GetStepName(int i) {
		WebElement ele = eutils.waitForElementClickable(
				driver.findElement(By.xpath("//mat-row[@id='mfgDisplayColId'][" + i + "]//mat-cell[2]")), 15);
		return ele.getText().trim();
	}

	By SearchStepName = By.xpath("//mat-table[@id='mfgMethodsTable']/ancestor::div/input[@id='searchParamId']");

	public void SeachStepName(String Stepname) throws Exception {
		WebElement ele = eutils.waitForElementClickable(SearchStepName, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, Stepname);
		Thread.sleep(500);

	}

	public void CheckStepCheckBoxonpopup(int i) {
		WebElement ele = eutils.waitForElementClickable(
				driver.findElement(By.xpath("//mat-row[@id='mfgDisplayColId'][" + i + "]//mat-cell[1]/mat-checkbox")),
				15);
		JsUtils.DoMouseHoverclick(ele);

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
 */
