package com.chemia.formulation.pages;

import java.awt.RenderingHints.Key;

import javax.swing.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;
import com.chemia.formulation.utils.Utilitys;

public class EmbaddedExcelPage extends BasePage {
	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;
	private ElementalUtilis elutils;

	public EmbaddedExcelPage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);
		elutils = new ElementalUtilis(driver);

	}

	By ExcelSearchBar = By.xpath("//input[contains(@id,'mat-input')]");

	public void SearchExcelTemplate(String dosage_Form_Name) throws Exception {
		WebElement ele = eutils.waitForElementPresence(ExcelSearchBar, 15);
		JsUtils.scrollIntoView(ele);
		// JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, dosage_Form_Name);

	}

	By AddExcelbutton = By.xpath("//mat-icon[contains(@id,'addEmbedExcelIconId')]");

	public void ClickOnAddExcelButton() {
		WebElement ele = eutils.waitForElementPresence(AddExcelbutton, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	By TemplateNameTextBox = By.xpath("//input[contains(@id,'templateNameId')]");

	public void EnterTemplateName(String Excel_Template_Name) {
		WebElement ele = eutils.waitForElementPresence(TemplateNameTextBox, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, Excel_Template_Name);
	}

	By TemplateDescriptionTextBox = By.xpath("//textarea[contains(@id,'descId')]");

	public void EnterTemplateDescription(String Excel_Template_Description) {
		WebElement ele = eutils.waitForElementPresence(TemplateDescriptionTextBox, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, Excel_Template_Description);
	}

	By uploadButton = By.xpath("//button[contains(@id,'formFileLg')]");

	public void ClickOnuploadExcelButton() {
		WebElement ele = eutils.waitForElementPresence(uploadButton, 15);
		if (ele.isEnabled()) {
			JsUtils.scrollIntoView(ele);
			JsUtils.doJsClick(ele);
		} else {
			System.out.println(ele + " is not enabled ot displaying");
		}
	}

	By saveButton = By.xpath("//button[@id='tempSavessId']");

	public void ClickOnsaveExcelButton() {
		WebElement ele = eutils.waitForElementPresence(saveButton, 15);
		JsUtils.doJsClick(ele);

	}

	By RemoveButton = By.xpath("//mat-icon[contains(@id,'removeEmbedExcelIconId')]");

	public void ClickOnremoveExcelButton() {
		WebElement ele = eutils.waitForElementPresence(RemoveButton, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	By EditExcelButton = By.xpath("//tr[1]//td[5]/mat-icon[contains(@id,'editEmb')]");

	public void ClickOnEditExcelButton() {

		WebElement ele = eutils.waitForElementPresence(EditExcelButton, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	By PreViewExcelButton = By.xpath("//tr[1]//td[5]/mat-icon[contains(@id,'preEmb')]");

	public void ClickOnViewExcelButton() {
		WebElement ele = eutils.waitForElementPresence(PreViewExcelButton, 115);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	By ViewPDFExcelButton = By.xpath("//tr[1]//td[5]/mat-icon[contains(@id,'prePDF')]");

	public void ClickOnViePDFwExcelButton() {
		WebElement ele = eutils.waitForElementPresence(ViewPDFExcelButton, 5);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);
	}

	// By ToggleButton =
	// By.xpath("//tr[1]//td[5]//mat-slide-toggle[contains(@id,'enableEmb')or
	// contains(@id,'disaEmb')]");
	By ToggleButton = By.xpath("//tr[1]//td[5]//button");

	public void ClickOnTogglebutton() {
		WebElement ele = eutils.waitForElementPresence(ToggleButton, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);

	}

	By DisableYesButton = By.xpath("//button[contains(@id,'enaDisaSavesIdss')]");

	public void DisableTemplate(String excelName) throws Exception {
		SearchExcelTemplate(excelName);
		Thread.sleep(500);
		ClickOnTogglebutton();
		Thread.sleep(1000);
		WebElement ele2 = eutils.waitForElementPresence(DisableYesButton, 15);
		JsUtils.doJsClick(ele2);
	}

	public void EnableTemplate(String ExcelName) throws Exception {
		SearchExcelTemplate(ExcelName);
		Thread.sleep(1000);
		ClickOnTogglebutton();
	}

	By UploadInput = By.xpath("//input[@id='formFileLog' and @type='file']");

	public void Uploadfile(String path) {
		WebElement ele = eutils.waitForElementPresence(UploadInput, 15);
		eutils.uploadfiles(ele, path);
	}

	public void CreateExcelTemplate(String TemplateName, String TemplatePath) throws Exception {
		ClickOnAddExcelButton();
		Thread.sleep(500);
		EnterTemplateName(TemplateName);
		Thread.sleep(500);
		Uploadfile(TemplatePath);
		Thread.sleep(500);
		ClickOnsaveExcelButton();

	}

	public boolean GetActiveColumn(String Template_Name) throws Exception {
		boolean act = false;
		SearchExcelTemplate(Template_Name);
		WebElement ele = eutils.waitForElementVisible(By.xpath("//tr[1]//td[4]"), 15);
		String GettedFromname = ele.getText().trim();
		if (GettedFromname.equals("Y")) {
			act = true;
		}
		return act;
	}

}
/*
 * 
 * 
 * 
 * 
 * 
 * 
 * F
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
