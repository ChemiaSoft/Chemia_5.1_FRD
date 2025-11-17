package com.chemia.formulation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class SuccessMessagePage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public SuccessMessagePage(WebDriver driver) {

		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	public String getSuccessMessage() {
		WebElement element = eutils
				.waitForElementPresence(By.xpath("//h1[normalize-space()='SUCCESS MESSAGE']/following::h2[1]"), 60);
		return eutils.GetText(element).trim();
	}

	public void clickEditExperimentLink() {
		WebElement element = eutils.waitForElementPresence(By.xpath("//h2[contains(text(),'edit')]/a"), 15);
		JsUtils.doJsClick(element);
	}

	public void clickViewExperimentLink() {
		WebElement element = eutils.waitForElementPresence(By.xpath("//h2[contains(text(),'view')]/a]"), 15);
		JsUtils.doJsClick(element);
	}

	public void ClickNoteBookLink() {
		WebElement element = eutils.waitForElementPresence(By.xpath("//h2[contains(text(),'notebook')]/a"), 151);
		JsUtils.doJsClick(element);
	}
	
	
	public void clickEditCloneExperimentLink() {
		WebElement element = eutils.waitForElementPresence(By.xpath("//h2[contains(text(),'edit the Cloned')]/a"), 15);
		JsUtils.doJsClick(element);
	}

	public void clickViewCloneExperimentLink() {
		WebElement element = eutils.waitForElementPresence(By.xpath("//h2[contains(text(),'view the Cloned')]/a"), 15);
		JsUtils.doJsClick(element);
	}
	
	
	

}
/*
*
**
**
**
**
**
**
**
**
**
**
**
**
**
**
***
*/
