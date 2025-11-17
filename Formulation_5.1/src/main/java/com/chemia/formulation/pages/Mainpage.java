package com.chemia.formulation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class Mainpage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public Mainpage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	// Locators
	@FindBy(xpath = "//img[contains(@alt,'ARD image')]")
	private WebElement analyticalRDLink;

	@FindBy(xpath = "//img[contains(@alt,'FRD image')]")
	private WebElement FormulationRDLink;
	
	@FindBy(xpath = "//img[contains(@alt,'CRD image')]")
	private WebElement ChemicalRDLink;

	@FindBy(xpath = "//h5[normalize-space()='Inventory and Equipment']")
	private WebElement labInventoryLink;

	@FindBy(xpath = "//h5[normalize-space()='Stability']")
	private WebElement stabilityLink;

	@FindBy(xpath = "//h5[normalize-space()='Reports']")
	private WebElement reportsLink;

	@FindBy(xpath = "//img[@alt='homepage']")
	private WebElement companyLogoImg;

	// supporting methods

	public void clickReports() {
		WebElement ele = eutils.waitForElementClickable(reportsLink, 15);
		eutils.doclick(ele);
	}

	public void clickAnalyticalRD() throws InterruptedException {
		WebElement ele = eutils.waitForElementClickable(analyticalRDLink, 15);
		eutils.doclick(ele);
	}

	public void clickFormulationRD() throws InterruptedException {
		WebElement ele = eutils.waitForElementClickable(FormulationRDLink, 15);
		eutils.doclick(ele);
	}

	public void clickLabInventory() {
		WebElement ele = eutils.waitForElementClickable(labInventoryLink, 15);
		eutils.doclick(ele);
	}

	public void clickStability() {
		WebElement ele = eutils.waitForElementClickable(stabilityLink, 15);
		eutils.doclick(ele);
	}

	public boolean isLogoDisplayed() {
		WebElement ele = eutils.waitForElementClickable(companyLogoImg, 15);
		return eutils.isElementDisplayed(ele);
	}

}
/*


















*/
