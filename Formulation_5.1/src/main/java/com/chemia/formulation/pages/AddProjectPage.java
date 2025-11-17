package com.chemia.formulation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class AddProjectPage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public AddProjectPage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	By projectNameFeild = By.xpath("//input[@formcontrolname='productName']");

	public void EnterProjectName(String projectName) {
		WebElement ele = eutils.waitForElementPresence(projectNameFeild, 10);
		eutils.DoSendkeys(ele, projectName);
	}

	By projectCodeFeild = By.xpath("//input[@formcontrolname='projectCode']");

	public void EnterProjectCode(String projectcode) {
		WebElement ele = eutils.waitForElementPresence(projectCodeFeild, 10);
		eutils.DoSendkeys(ele, projectcode);
	}

	By CustomerFeild = By.xpath("//input[@formcontrolname='customeorMarket']");

	public void EntercostmerName(String CustmerName) {
		WebElement ele = eutils.waitForElementPresence(CustomerFeild, 10);
		eutils.DoSendkeys(ele, CustmerName);
	}

	By DescriptionFeild = By.xpath("//textarea[@formcontrolname='description']");

	public void EnterDescription(String Desctiption) {
		WebElement ele = eutils.waitForElementPresence(DescriptionFeild, 10);
		eutils.DoSendkeys(ele, Desctiption);

	}

	By saveProjectButton = By.xpath("//button[@id='addNewProjectbtn']");

	public void ClickSaveProjectButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(saveProjectButton, 10);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);

	}

	public void CreateProject(String ProCode, String ProName, String CusName, String Description) throws Exception {
		
		EnterProjectCode(ProCode);
		Thread.sleep(500);
		EnterProjectName(ProName);
		Thread.sleep(500);
		EntercostmerName(CusName);
		Thread.sleep(500);
		EnterDescription(Description);
		Thread.sleep(500);
		ClickSaveProjectButton();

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
 */