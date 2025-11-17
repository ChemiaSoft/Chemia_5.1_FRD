
package com.chemia.formulation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class ObservationParametersPage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public ObservationParametersPage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	By AddObservationParameterButton = By.xpath("//mat-icon[@id='addObserParamId']");

	public void ClickOnAddObservationParameterButton() {
		WebElement ele = eutils.waitForElementPresence(AddObservationParameterButton, 15);
		JsUtils.doJsClick(ele);

	}

	By paramNameTextBox = By.xpath("//input[@id='paramNamesId']");

	public void EnterparameterName(String ParameterName) {
		WebElement ele = eutils.waitForElementPresence(paramNameTextBox, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, ParameterName);

	}

	By paramDescriptionTextBox = By.xpath("//textarea[@id='paramdescriptionsId']");

	public void EnterparameterDescription(String ParameterDescription) {
		WebElement ele = eutils.waitForElementPresence(paramDescriptionTextBox, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, ParameterDescription);

	}

	public void SelectParameterType(String ParameterType) throws InterruptedException {
		WebElement ele1 = eutils.waitForElementPresence(
				By.xpath("//th[normalize-space(text()) = 'Parameter Datatype:']//following::chevrondownicon[1]"), 15);
		JsUtils.doJsClick(ele1);
		Thread.sleep(1000);

		WebElement ele2 = eutils.waitForElementPresence(
				By.xpath("//li[@role='option']/span[contains(text(),'" + ParameterType + "')]"), 15);
		JsUtils.scrollIntoView(ele2);
		JsUtils.doJsClick(ele2);
	}

	By paramUnitTextBox = By.xpath("//input[@id='paramUnitsId']");

	public void EnterparameterunitTextbox(String Unit) {
		WebElement ele = eutils.waitForElementPresence(paramUnitTextBox, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, Unit);

	}

	public void SelectIsRange(String RangeType) throws InterruptedException {
		WebElement ele1 = eutils.waitForElementPresence(
				By.xpath("//th[normalize-space(text()) = 'Param Unit:']//following::chevrondownicon[1]"), 15);
		JsUtils.doJsClick(ele1);
		Thread.sleep(500);

		WebElement ele2 = eutils.waitForElementPresence(
				By.xpath("//li[@role='option']/span[contains(text(),'" + RangeType + "')]"), 15);
		JsUtils.scrollIntoView(ele2);
		JsUtils.doJsClick(ele2);
	}

	By LowerRangeTextBox = By.xpath("//input[@id='normalLowerRangesId']");

	public void EnterLowerRange(String LowerRange) {
		WebElement ele = eutils.waitForElementPresence(LowerRangeTextBox, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, LowerRange);

	}

	By UpperRangeTextBox = By.xpath("//input[@id='normalUpperRangesId']");

	public void EnterUpperRange(String upperrange) {
		WebElement ele = eutils.waitForElementPresence(UpperRangeTextBox, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, upperrange);

	}

	// th[normalize-space(text()) = 'Length
	// Category:']//following::chevrondownicon[1]

	public void SelcetLengthCataogary(String LengthType) throws InterruptedException {
		WebElement ele1 = eutils.waitForElementPresence(
				By.xpath("//th[normalize-space(text()) = 'Length Category:']//following::chevrondownicon[1]"), 15);
		JsUtils.doJsClick(ele1);
		Thread.sleep(500);

		WebElement ele2 = eutils.waitForElementPresence(
				By.xpath("//li[@role='option']/span[contains(text(),'" + LengthType + "')]"), 15);
		JsUtils.scrollIntoView(ele2);
		JsUtils.doJsClick(ele2);
	}

	By SaveButton = By.xpath("//button[@id='saveObserParamId']");

	public void ClickOnSaveObsParaButton() {
		WebElement ele = eutils.waitForElementPresence(SaveButton, 15);
		JsUtils.doJsClick(ele);

	}

	By SearchButton = By.xpath("//input[contains(@placeholder,'Search')]");

	public void SearchObservationParameter(String ParameterName) {
		WebElement ele = eutils.waitForElementPresence(SearchButton, 15);
		JsUtils.doJsClick(ele);
		eutils.DoSendkeys(ele, ParameterName);

	}

	By ClickEditButton = By.xpath("//tr[1]//td[10]/mat-icon[@title='Edit']");

	public void clickonEditbutton() {
		WebElement ele = eutils.waitForElementPresence(ClickEditButton, 15);
		JsUtils.doJsClick(ele);
	}

	By ClickDisableButton = By.xpath("//button[@id='disableObserParamId']");

	public void clickOnDisabelbutton() {
		WebElement ele = eutils.waitForElementPresence(ClickDisableButton, 15);
		JsUtils.doJsClick(ele);
	}

	By ClickYesOnDisableButton = By.xpath("//button[@id='enaDisaSaveObserParamId']");

	public void ClickYesOnDisableButton() {
		WebElement ele = eutils.waitForElementPresence(ClickYesOnDisableButton, 15);
		JsUtils.doJsClick(ele);
	}

	By ClickOnEnableButton = By.xpath("//tr[1]//td[10]//button[@role='switch']");

	public void ClickOnEnableButton(String ParameterName) throws Exception {
		
		SearchObservationParameter(ParameterName);
		Thread.sleep(1000);
		WebElement ele = eutils.waitForElementPresence(ClickOnEnableButton, 15);
		JsUtils.doJsClick(ele);
		
	}

	By CancelObservationPopup = By.xpath("//button[@id='saveCancelButtonObserParamId']");

	public void clickoncancelbutton() {

		WebElement ele = eutils.waitForElementPresence(CancelObservationPopup, 15);
		if (ele.isDisplayed()) {
			JsUtils.doJsClick(ele);
		}

	}

	public boolean GetActiveColumn(String ParmeterName) {
		boolean act = false;
		SearchObservationParameter(ParmeterName);
		WebElement ele = eutils.waitForElementPresence(By.xpath("//tr[1]//td[9]"), 15);
		String GettedFromname = ele.getText().trim();
		if (GettedFromname.equals("Y")) {
			act = true;
		}
		return act;
	}

	public void CreateObservationParameter(String ParameterName, String ParameterType, String ParameterUnit,
			Integer Upperrange, Integer LowerRange, String IsRange, String Length, String Description)
			throws InterruptedException {

		ClickOnAddObservationParameterButton();
		Thread.sleep(500);
		if (ParameterName != null) {
			EnterparameterName(ParameterName);
		}
		Thread.sleep(500);
		if (Description != null) {
			EnterparameterDescription(Description);
		}
		Thread.sleep(500);
		if (ParameterType != null) {
			SelectParameterType(ParameterType);
		}
		Thread.sleep(500);
		if (ParameterUnit != null) {
			EnterparameterunitTextbox(ParameterUnit);
		}
		Thread.sleep(500);
		if (IsRange != null) {
			SelectIsRange(IsRange);
		}
		Thread.sleep(500);
		if (Upperrange != null) {
			EnterUpperRange(Upperrange.toString());
		}
		Thread.sleep(500);
		if (LowerRange != null) {
			EnterLowerRange(LowerRange.toString());
		}
		Thread.sleep(500);
		if (Length != null) {
			SelcetLengthCataogary(Length);
		}
		Thread.sleep(1000);
		ClickOnSaveObsParaButton();

	}

	By EnableObservationParameter = By.xpath("//tr[1]//td/mat-slide-toggle");
	By EditObservationButton = By.xpath("//tr[1]//td/mat-icon[contains(@id,'obsicon')]");

	public void ClickOnEditObservationButton() {

		WebElement ele = eutils.waitForElementPresence(EditObservationButton, 15);
		JsUtils.doJsClick(ele);

	}

	public void Disable_observationParameter(String parameterName) throws Exception {

		SearchObservationParameter(parameterName);
		Thread.sleep(500);
		clickonEditbutton();
		Thread.sleep(500);
		clickOnDisabelbutton();
		Thread.sleep(500);
		ClickYesOnDisableButton();

	}

//	public void CreateObservationParameter2(String ParameterName, String ParameterType, String ParameterUnit,
//			double Upperrange, double LowerRange, String IsRange, String Length, String Description)
//			throws InterruptedException {
//
//		ClickOnAddObservationParameterButton();
//		Thread.sleep(500);
//		if (ParameterName != null) {
//			EnterparameterName(ParameterName);
//		}
//		Thread.sleep(500);
//		if (Description != null) {
//			EnterparameterDescription(Description);
//		}
//		Thread.sleep(500);
//		if (ParameterType != null) {
//			SelectParameterType(ParameterType);
//		}
//		Thread.sleep(500);
//		if (ParameterUnit != null) {
//			EnterparameterunitTextbox(ParameterUnit);
//		}
//		Thread.sleep(500);
//		if (IsRange != null) {
//			SelectIsRange(IsRange);
//		}
//		Thread.sleep(500);
//		if (Upperrange != 0) {
//			EnterUpperRange(Upperrange.);
//		}
//		Thread.sleep(500);
//		if (LowerRange != 0) {
//			EnterLowerRange(LowerRange);
//		}
//		Thread.sleep(500);
//		if (Length != null) {
//			SelcetLengthCataogary(Length);
//		}
//		Thread.sleep(500);
//		ClickOnSaveObsParaButton();
//
//	}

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
 */
