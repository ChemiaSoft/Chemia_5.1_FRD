package com.chemia.formulation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.ExtentReportListeners;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class QaSettingsPage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;
	private ExtentReportListeners ExtentReport;

	public QaSettingsPage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	By UploadChecKbox = By.xpath("//p-checkbox[@id='fdAtchUpAuthPCheckBoxId']//input");

	public void UnCheckUploadFileAuthCheckBox() {

		WebElement ele = eutils.waitForElementPresence(UploadChecKbox, 15);
		boolean Checkbox = ele.isSelected();
		if (Checkbox == true) {
			JsUtils.DoMouseHoverclick(ele);
		} else {
			System.out.println("Upload checkbox is already unchecked");
		}

	}

	By ExperimentSaveCheckBox = By.xpath("//p-checkbox[@id='fdExpSavAuthnPCheckBoxId']//input");

	public void UnCheckExperimentSaveAuthCheckBox() {

		WebElement ele = eutils.waitForElementPresence(UploadChecKbox, 15);
		boolean Checkbox = ele.isSelected();
		if (Checkbox == true) {
			JsUtils.DoMouseHoverclick(ele);
		} else {
			System.out.println("Experiment Save authentication checkbox is already unchecked");
		}

	}

	By FormulaDisableRadioButton = By.xpath("//p-radiobutton[@id='incForAppEnaButId']//input");

	public void SelectDisableFormulaApprovalRadioButton() {

		WebElement ele = eutils.waitForElementPresence(FormulaDisableRadioButton, 15);
		boolean Checkbox = ele.isSelected();
		if (Checkbox == true) {
			JsUtils.DoMouseHoverclick(ele);
		} else {
			System.out.println("formula approval disable RadioButton is already selected");
		}

	}

	By FormulaEnableRadioButton = By.xpath("//p-radiobutton[@id='incForAppEnaButId']//input");

	public void SelectEnableFormulaApprovalRadioButton() {

		WebElement ele = eutils.waitForElementPresence(FormulaEnableRadioButton, 15);
		boolean Checkbox = ele.isSelected();
		if (Checkbox == false) {
			JsUtils.DoMouseHoverclick(ele);
		} else {
			System.out.println("formula approval Enable RadioButton is already selected");
		}

	}

	// By ExperimentBatchNo4Setting =
	// By.xpath("//p-radiobutton[@id='IncludeFormulaApproval']//input");

	public void SelectExpBatchNumberSetting(int i) {

		By ExperimentBatchNoSetting = By
				.xpath("//p-radiobutton[@id='btchNumExpCodeButId' and @value='" + i + "']//input");

		WebElement ele = eutils.waitForElementPresence(ExperimentBatchNoSetting, 15);
		boolean Checkbox = ele.isSelected();
		if (Checkbox == true) {
			JsUtils.DoMouseHoverclick(ele);
		} else {
			System.out.println("formula approval Enable RadioButton is already selected");
		}

	}

	By IncludeActivityTimeCheckBox = By.xpath("//p-checkbox[@id='fdInclActiTimePCheckBoxId']//input");

	public void UnCheckincludeActivityTimeCheckBox() {

		WebElement ele = eutils.waitForElementPresence(IncludeActivityTimeCheckBox, 15);
		boolean Checkbox = ele.isSelected();
		if (Checkbox == true) {
			JsUtils.DoMouseHoverclick(ele);
		} else {
			System.out.println(" Include activity time checkbox is already unchecked");
		}

	}

	By VerificationCheckBox = By.xpath("//p-checkbox[@id='fdInclFLowtPCheckBoxId']//input");

	public void CheckIncludeVerificationCheckBox() {

		WebElement ele = eutils.waitForElementPresence(VerificationCheckBox, 15);
		boolean Checkbox = ele.isSelected();
		if (Checkbox == false) {
			JsUtils.DoMouseHoverclick(ele);
		} else {
			System.out.println("Include Verification checkbox is already unchecked");
		}

	}

	By SaveExpRemarksCheckBox = By.xpath("//p-checkbox[@id='fdVerComntSavePCheckBoxId']//input");

	public void CheckSaveExpRemarksCheckBox() {

		WebElement ele = eutils.waitForElementPresence(SaveExpRemarksCheckBox, 15);
		boolean Checkbox = ele.isSelected();
		if (Checkbox == false) {
			JsUtils.DoMouseHoverclick(ele);
		} else {
			System.out.println("Save Experiment checkbox is already unchecked");
		}

	}

	By SaveSettingButton = By.xpath("//span[text()='Save']");

	public void ClickSaveSettingsButton() {

		WebElement ele = eutils.waitForElementPresence(SaveSettingButton, 15);
		JsUtils.scrollIntoView(ele);
		JsUtils.doJsClick(ele);

	}

	By Commentspopup = By.xpath("//textarea");

	public void EnterComments(String Comments) {

		WebElement ele = eutils.waitForElementPresence(Commentspopup, 15);
		eutils.DoSendkeys(ele, Comments);

	}

	By YesButtonOnCommentsPopup = By.xpath("//button[@id='handleConfirmationbtn' and @label='Yes']");

	public void ClickYesButtonOnCommentsPopup() {

		WebElement ele = eutils.waitForElementPresence(YesButtonOnCommentsPopup, 15);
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
 */
