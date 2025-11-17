package com.chemia.formulation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class DosagFormPage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public DosagFormPage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	// Dosage Form search bar
	By DosageFormSearchBar = By.xpath("//input[contains(@id,'mat-input')]");

	public void ClickOnSearchDosageForm(String dosage_Form_Name) {
		WebElement ele = eutils.waitForElementPresence(DosageFormSearchBar, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, dosage_Form_Name);
	}

	// Add Button dosage form page
	By AddDosageFormButton = By.xpath("//mat-icon[@id='addDosgFormIconId']");

	public void ClickOnAddButton() {
		WebElement ele = eutils.waitForElementPresence(AddDosageFormButton, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);

	}

	// Save button on add dosage form popup
	By SaveButtonOnAddDosageform = By.id("saveMFGMethodsId");

	public void ClickOnSaveDosageFromButton() {
		WebElement ele = eutils.waitForElementPresence(SaveButtonOnAddDosageform, 15);
		eutils.doclick(ele);

	}

	// Cancel button on add dosage form popup
	By CanacelButtonOnAddDosageform = By.id("saveCancelMfgMethodButtonId");

	public void ClickOnCancelDosageFromButton() {
		WebElement ele = eutils.waitForElementPresence(CanacelButtonOnAddDosageform, 15);
		eutils.doclick(ele);

	}

	// Yes button on Confirm Dosage Form Disable
	By YesButtonOnDisablepopup = By.xpath("//button[contains(@id,'enaDisableSaveId')]");

	public void ClickOnYesButtonOnDisablepopupn() {
		WebElement ele = eutils.waitForElementPresence(YesButtonOnDisablepopup, 15);
		eutils.doclick(ele);

	}

	// No button on Confirm Dosage Form Disable
	By NoButtonOnDisablepopup = By.id("enaDisableCancelId");

	public void ClickOnNoButtonOnDisablepopup() {
		WebElement ele = eutils.waitForElementPresence(NoButtonOnDisablepopup, 15);
		eutils.doclick(ele);

	}

	// Dosage form text box on add new dosage form popup
	By DosageFormName = By.xpath("//input[contains(@id,'dosageFormsId')]");

	public void EnterDosageFormName(String Dosage_Form_Name) {
		WebElement ele = eutils.waitForElementPresence(DosageFormName, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, Dosage_Form_Name);
	}

	// Form Type Drop Down

	By TemplateTypeDropdown = By.xpath("//p-select[@id='templateTypesId']/span");

	public void clickONFormTypdropdown() {
		WebElement ele = eutils.waitForElementPresence(TemplateTypeDropdown, 15);
		JsUtils.doJsClick(ele);

//		driver.findElement(By.xpath("//th[contains(normalize-space(),'Template Type:')]/following::chevrondownicon[1]"))
//				.click();

	}

	// Get Form type from Template type dropdown
	By FormType = By.xpath("//span[@role='combobox' and not(contains(@aria-label, 'Select Project'))]");

	public String GetFormType() {
		WebElement ele = eutils.waitForElementPresence(FormType, 15);
		JsUtils.scrollIntoView(ele);
		return eutils.GetText(ele).toString();

	}

	// Select Form type on drop down list

	public void SelectFormType(String FormType) {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//li[@aria-label='" + FormType.trim() + "']"), 15);
		JsUtils.scrollIntoView(ele);
		eutils.doclick(ele);

	}

	public void CreateDosageForm(String DosageFromName, String FormType) throws Exception {

		ClickOnAddButton();
		Thread.sleep(1000);
		EnterDosageFormName(DosageFromName);
		Thread.sleep(1000);
		clickONFormTypdropdown();
		Thread.sleep(1000);
		SelectFormType(FormType);
		Thread.sleep(1000);
		ClickOnSaveDosageFromButton();

	}

	public void CheckDosageFormPage() throws Exception {

		String url = driver.getCurrentUrl();

		if (url == null || !url.contains("dosageForm")) {

			LeftMenu lm = new LeftMenu(driver);
			lm.NavigateToDosageFormPage();

		}

	}

	public boolean CheckDosageFormCreated(String FormName) {
		boolean act = false;
		ClickOnSearchDosageForm(FormName);

		WebElement ele = eutils.waitForElementPresence(By.xpath("//tr[@id='dosageFormItemPerPage']//td[3]"), 15);
		String GettedFromname = ele.getText().trim();

		if (GettedFromname.equals(FormName)) {
			act = true;
		}
		return act;
	}

	public boolean GetActiveColumn(String FormName) {
		boolean act = false;
		ClickOnSearchDosageForm(FormName);

		WebElement ele = eutils.waitForElementPresence(By.xpath("//tr[@id='dosageFormItemPerPage']//td[5]"), 15);

		String GettedFromname = ele.getText().trim();

		if (GettedFromname.equals("Y")) {
			act = true;
		}
		return act;
	}

	public void ClickOnFormDisableButton(String FormName) throws InterruptedException {
		Thread.sleep(1000);
		ClickOnSearchDosageForm(FormName);
		Thread.sleep(1000);
		WebElement ele = eutils.waitForElementPresence(By.xpath("//td[6]/mat-slide-toggle[@title='Disable']//button"),
				15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);
		ClickOnYesButtonOnDisablepopupn();

	}

	public void ClickOnFormEnableButton(String FormName) throws InterruptedException {
		ClickOnSearchDosageForm(FormName);
		Thread.sleep(1000);

		WebElement ele = eutils.waitForElementPresence(By.xpath("//td[6]/mat-slide-toggle[@title='Enable']//button"),
				15);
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
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 */
