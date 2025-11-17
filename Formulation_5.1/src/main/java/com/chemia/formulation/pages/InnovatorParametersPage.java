package com.chemia.formulation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class InnovatorParametersPage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public InnovatorParametersPage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	By Showbutton = By.xpath("//mat-icon[@id='showInvParamIconId']");

	public void ClickOnShowButton() {
		WebElement ele = eutils.waitForElementPresence(Showbutton, 15);
		JsUtils.doJsClick(ele);

	}

	By DosageFormDropDown = By.xpath("//mat-icon[@id='showInvParamIconId']/parent::div//chevrondownicon");

	public void ClickOnDosageFormDropDown() {
		WebElement ele = eutils.waitForElementPresence(DosageFormDropDown, 15);
		JsUtils.doJsClick(ele);

	}

	By DosageFormsearchBar = By.xpath("//input[@role='searchbox']");
	By Dform = By.xpath("//li[@role='option']");

	public void SelectDosageForm(String Dosage_Form_Name) throws Exception {
		ClickOnDosageFormDropDown();
		Thread.sleep(500);
		WebElement ele = eutils.waitForElementPresence(DosageFormsearchBar, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, Dosage_Form_Name);
		Thread.sleep(500);

		WebElement ele2 = eutils.waitForElementPresence(Dform, 15);
		JsUtils.doJsClick(ele);
		eutils.doclick(ele2);
		Thread.sleep(500);

		ClickOnShowButton();

	}

	By AddObsParameterButton = By.xpath("//button[@id='addSteBtnIiids']");

	public void ClickOnAddbutton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(AddObsParameterButton,15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);

	}

	By InsertObsParameterButton = By.xpath("//button[@id='insertStepBtnIdds']");

	public void ClickOnInsertbutton() {
		WebElement ele = eutils.waitForElementPresence(InsertObsParameterButton, 15);
		JsUtils.doJsClick(ele);

	}

	By RemoveObsParameterButton = By.xpath("//button[@id='removeStepBtnIdds']");

	public void ClickOnRemovebutton() {
		WebElement ele = eutils.waitForElementPresence(RemoveObsParameterButton, 15);
		JsUtils.doJsClick(ele);

	}

	By SearchObsParameter = By.xpath("//input[@id='searchParamid']");

	public void SearchObservationParameter(String Observation_Parameter) throws Exception {
		WebElement ele = eutils.waitForElementPresence(SearchObsParameter, 15);
		eutils.clear(ele);
		eutils.DoSendkeys(ele, Observation_Parameter);
		Thread.sleep(500);

	}

	By SaveparameterButton = By.xpath("//button[@id='saveInsertParamId']");

	public void ClickOnSaveParameterButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(SaveparameterButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	By mandatorydropdown = By.xpath("//mat-row//mat-cell[5]//div[@role='button']");

	public void ClickOnMandatorydropdown() {
		WebElement ele = eutils.waitForElementPresence(mandatorydropdown, 15);
		JsUtils.doJsClick(ele);

	}

	By yesRemoveButton = By.xpath("//button[@id='removeSaveParamId']");

	public void ClickOnRemoveyesbutton() {
		WebElement ele = eutils.waitForElementPresence(yesRemoveButton, 15);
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

	By Checkboxonpopup = By.xpath("//mat-table[@id='mfgMethodsTable']//mat-row//mat-checkbox");

	public void SelectObservationparameter(int i) {
		WebElement ele = eutils.waitForElementPresence(
				By.xpath("//mat-table[@id='mfgMethodsTable']//mat-row[" + i + "]//mat-checkbox//div[3]"), 15);
		JsUtils.DoMouseHoverclick(ele);

//		driver.findElement(By.xpath("//mat-table[@id='mfgMethodsTable']//mat-row[" + i + "]//mat-checkbox//div[3]"))
//				.click();

	}

	public void SelectParameterstoadd(String Observation_Parameter, int i) throws Exception {

		SearchObservationParameter(Observation_Parameter);
		SelectObservationparameter(i);
		ClickOnMandatorydropdown();
		SelectOptionN();

	}

	public String GetParamNamecolumn(int i) throws Exception {

		WebElement parameter = eutils.waitForElementPresence(By.xpath("//tr[" + i + "]//td[3]"), 15);
		return parameter.getText().trim();

	}

	public void SelectObservationParameter(int i) throws Exception {

		WebElement OBPChckbox = eutils.waitForElementPresence(By.xpath("//tbody//tr[" + i + "]//td[1]/mat-checkbox"),
				15);
		JsUtils.DoMouseHoverclick(OBPChckbox);

	}

	public void clickontooglebutton(int i) throws Exception {

		Thread.sleep(1000);
		WebElement tooglbutton = eutils.waitForElementPresence(By.xpath("//tr[" + i + "]//td[7]//mat-slide-toggle"), 15);
		eutils.doclick(tooglbutton);
		Thread.sleep(1000);

	}

	public void insertObservationParametet(int i, String InSertParameter, int j) throws Exception {

		SelectObservationParameter(i);
		Thread.sleep(500);
		ClickOnInsertbutton();
		Thread.sleep(500);
		SelectParameterstoadd(InSertParameter, j);
		Thread.sleep(500);
		ClickOnSaveParameterButton();

	}

	public void RemoveObservationParameter(int i) throws Exception {

		SelectObservationParameter(i);
		Thread.sleep(500);
		ClickOnRemovebutton();
		Thread.sleep(1000);
		ClickOnRemoveyesbutton();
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
 */
