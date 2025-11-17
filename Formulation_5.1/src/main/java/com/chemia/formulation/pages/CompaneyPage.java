package com.chemia.formulation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class CompaneyPage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public CompaneyPage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	public void setCompanyName(String companyName) {
		WebElement element = eutils.waitForElementPresence(By.xpath("//input[@type='text']"), 10);
		eutils.DoSendkeys(element, companyName);

	}

	public void ClickNextButton() {
		WebElement element = eutils.waitForElementPresence(By.xpath("//button[contains(text(),'Next')]"), 10);
		eutils.doclick(element);

	}

	public String GetCompaneyName() {
		WebElement element = eutils.waitForElementPresence(By.xpath("//input[@type='text']"), 10);
		return eutils.GetText(element).toString();

	}

	public boolean IsCompaneyLogoIsDisplayed() {
		WebElement element = eutils.waitForElementPresence(By.xpath("//span/img[@alt='Chemia Logo Not Found']"), 30);
		return eutils.isElementDisplayed(element);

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
 * 
 * 
 */
