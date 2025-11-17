package com.chemia.formulation.pages;

import javax.xml.xpath.XPath;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class LandingDashboardPage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;
	private Alert alert;

	public LandingDashboardPage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	// Click on OK button for Alert popup
	public void ClickOkOnAlertPopup() {
		try {
			alert = wait.until(ExpectedConditions.alertIsPresent());
			// If alert appears, accept it
			String alerttext = alert.getText();
			alert.accept();
			System.out.println("Clickd on OK button for alert" + alerttext);
		} catch (Exception e) {
			// If no alert appears within 5 seconds, skip
			System.out.println("Alert popup is not displayed");
		}
	}

	// Companey Logo on Landing Page
	By companyLogoImg = By.xpath("//img[@id='companyLogoImgId']");

	public void waitForLogo() {
		eutils.waitForElementPresence(By.xpath("//img[@id='companyLogoImgId']"), 30);
	}

	public boolean isLogoDisplayed() {
		WebElement ele = eutils.waitForElementVisible(companyLogoImg, 30);
		return eutils.isElementDisplayed(ele);
	}

	// Home button on Header
	By HeaderHomeButton = By.xpath("//a[@id='home']/mat-icon");

	public void ClickOnHeaderHomeButton() throws InterruptedException {
		WebElement ele = eutils.waitForElementPresence(HeaderHomeButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);
	}

	// Search button on Header
	By Headersearch = By.xpath("//a[@id='searchMainId']/mat-icon");

	public void ClickOnSearchHomeButton() {
		WebElement ele = eutils.waitForElementPresence(Headersearch, 15);
		JsUtils.doJsClick(ele);
	}

	// user Icon on dashboard
	By userIcon = By.xpath("//button[@id='toglebtn']/em[@id='userIconId']");

	public void ClickOnUserIcon() {
		WebElement ele = eutils.waitForElementPresence(userIcon, 15);
		JsUtils.doJsClick(ele);
	}

	// Logout button on dashboard
	By LogoutButton = By.xpath("//span[contains(text(),'Logout')]");

	public void ClickOnLogoutButton() {
		WebElement ele = eutils.waitForElementPresence(LogoutButton, 15);
		JsUtils.doJsClick(ele);
	}

	// Add Project button on dashboard
	By AddprojectButton = By.xpath("//a[@id='addProject']");

	public void ClickOnAddprojectButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(AddprojectButton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(1000);
	}

	By SelectProjectDropDown = By.xpath("//span[@aria-label='Select Project']");

	public void ClickOnSelectProjectDropdown() throws Exception {
		WebElement ele = eutils.waitForElementPresence(SelectProjectDropDown, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);
	}

	By ProjectSeachBar = By.xpath("//input[@type='text']");

	public void EnterProjectName(String ProName) throws Exception {
		WebElement ele = eutils.waitForElementPresence(ProjectSeachBar, 15);
		eutils.DoSendkeys(ele, ProName);
		Thread.sleep(500);
	}

	By SearchedProject = By.xpath("//li[@role='option' and contains(@id,'projects')]");

	public void ClickOnSearchedProject() throws Exception {
		WebElement ele = eutils.waitForElementPresence(SearchedProject, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);
	}

	By Gobutton = By.xpath("//button[@id='go']");

	public void ClickOnGoButton() throws Exception {
		WebElement ele = eutils.waitForElementPresence(Gobutton, 15);
		JsUtils.doJsClick(ele);
		Thread.sleep(500);
	}

	public void NavigateToProject(String Project) throws Exception {
		ClickOnHeaderHomeButton();
		Thread.sleep(500);
		ClickOnSelectProjectDropdown();
		Thread.sleep(500);
		EnterProjectName(Project);
		Thread.sleep(500);
		ClickOnSearchedProject();
		Thread.sleep(500);
		ClickOnGoButton();
		Thread.sleep(1000);

	}

	public void ClickCloseButton() {

		WebElement ele = eutils.waitForElementPresence(By.xpath("//button[@aria-label='Close']"), 15);
		JsUtils.doJsClick(ele);

	}

	/*
	 * 
	 * 
	 */
	// Breadcrumbs

	By ProdutBreadcrumb = By.xpath("//a[contains(@href,'projectEditor')]");

	public void ClickProductBreadcrumb() throws Exception {

		WebElement ele = eutils.waitForElementPresence(ProdutBreadcrumb, 15);
		JsUtils.DoMouseHoverclick(ele);
		Thread.sleep(1000);

	}

	By NoteBookBreadcrumb = By.xpath("//a[contains(@href,'notebookEditor')]");

	public void ClickNoteBookBreadcrumb() {

		WebElement ele = eutils.waitForElementPresence(NoteBookBreadcrumb, 15);
		JsUtils.DoMouseHoverclick(ele);

	}

	By VersionHystoryBreadcrumb = By.xpath("//a[contains(@href,'experimentVersions')]");

	public void ClickVersionHystoryBreadcrumb() {

		WebElement ele = eutils.waitForElementPresence(VersionHystoryBreadcrumb, 15);
		JsUtils.DoMouseHoverclick(ele);

	}

	/*
	 * 
	 * 
	 */

	By TostMessage = By.xpath("//div[contains(@class,'p-toast-summary')]"); // Tost Message

	public String GetTostMessage() {

		try {
			Thread.sleep(500);
		} catch (Exception e) {

		}
		WebElement ele = eutils.waitForElementPresence(TostMessage, 15);

		String message = eutils.GetText(ele).toString().trim();
		return message;

	}

	By TostMessage2 = By.xpath("//div[contains(@class,'p-toast-detail')]"); // Tost Message

	public String GetTostMessage2() {
		try {
			Thread.sleep(500);
		} catch (Exception e) {

		}
		WebElement ele = eutils.waitForElementPresence(TostMessage2, 15);
		String message = eutils.GetText(ele).toString().trim();
		return message;

	}

	By CloseButton = By.xpath("//button[@aria-label='Close']");

	public void CloseTostMessage() {

		try {
			WebElement ele2 = eutils.waitForElementPresence(CloseButton, 15);
			JsUtils.doJsClick(ele2);
			Thread.sleep(500);

		} catch (Exception e) {

		}
	}

//	public void waitForLoaderRemoval() {
//		try {
//			WebElement ele = eutils.waitForElementVisible(By.xpath("//div[contains(@class,'cssload-speeding-wheel')]"),
//					5);
//			if (ele.isDisplayed()) {
//				eutils.waitForElementInVisible(By.xpath("//div[contains(@class,'cssload-speeding-wheel')]"));
//			}
//
//		} catch (Exception e) {
//			System.out.println("Loader not displayed, continuing execution.");
//		}
//	}
	
	
	
	
	public void waitForLoaderRemoval() {
		try {
//			WebElement ele = eutils.waitForElementVisible(By.xpath("//div[contains(@class,'cssload-speeding-wheel')]"),
//					5);
//			if (ele.isDisplayed()) {
				eutils.waitForElementInVisible(By.xpath("//div[contains(@class,'cssload-speeding-wheel')]"));
//			}

		} catch (Exception e) {
			System.out.println("Loader not displayed, continuing execution.");
		}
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
 */
