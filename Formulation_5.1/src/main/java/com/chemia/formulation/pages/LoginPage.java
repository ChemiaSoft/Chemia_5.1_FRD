package com.chemia.formulation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.chemia.formulation.utils.ElementalUtilis;
import com.chemia.formulation.utils.JavaScriptAndActionsUtils;

public class LoginPage extends BasePage {

	private ElementalUtilis eutils;
	private JavaScriptAndActionsUtils JsUtils;

	public LoginPage(WebDriver driver) {
		super(driver);
		eutils = new ElementalUtilis(driver);
		JsUtils = new JavaScriptAndActionsUtils(driver);

	}

	// Locators
	@FindBy(xpath = "//input[@name='username']")
	private WebElement usernameInput; // Username text field

	@FindBy(xpath = "//input[@name='password']")
	private WebElement passwordInput; // Password text field

	@FindBy(xpath = "//button[contains(text(),login)]")
	private WebElement loginButton;// Login button

	@FindBy(xpath = "//div[contains(@class,'p-toast-summary') and @data-pc-section='summary']")
	private WebElement confirmationMessage;

	@FindBy(xpath = "//p-dialog//span[text()='Multiple Login']")
	WebElement multipleLoginPopup; // multiple login popup

	@FindBy(xpath = "//p-dialog//span[contains(text(),'Yes')]")
	WebElement multipleLoginPopupYesButton; // multiple login popup yes button

	@FindBy(xpath = "//span[contains(text(),'No')]")
	WebElement multipleLoginPopupNoButton; // multiple login popup no button

	// Suporting Methods

	public void SetUserID(String User_ID) {
		WebElement ele = eutils.waitForElementClickable(usernameInput, 15);
		eutils.DoSendkeys(ele, User_ID);

	}

	public void SetUserPassword(String User_Password) {
		WebElement ele = eutils.waitForElementClickable(passwordInput, 15);
		eutils.DoSendkeys(ele, User_Password);

	}

	public void ClickLoginButton() {
		WebElement ele = eutils.waitForElementClickable(loginButton, 15);
		eutils.doclick(ele);

	}

	public boolean isMultiLoginPopupDisplayed() throws InterruptedException {
		Thread.sleep(1000);
		return eutils.isElementDisplayed(multipleLoginPopup);
	}

	public void clickMultiLoginYesButton() {
		WebElement element = eutils.waitForElementClickable(multipleLoginPopupYesButton, 15);
		eutils.doclick(element);

	}

	public String getConfirmationMessage() {
		WebElement element = eutils.waitForElementClickable(confirmationMessage, 15);
		return eutils.GetText(element);
	}

	public void SetUserNamePassword(String UserID, String Password) throws InterruptedException {

		SetUserID(UserID);
		SetUserPassword(Password);
		ClickLoginButton();
		if (isMultiLoginPopupDisplayed()) {
			clickMultiLoginYesButton();
			Thread.sleep(3000);
			ClickLoginButton();
		}

	}

//	@FindBy(xpath = "//input[@name='username']/preceding::img[@class='dark-logo' and contains(@src,'http')]")
//	private WebElement companyLogo;

	By companyLogo = By.xpath("//input[@name='username']/preceding::img[@class='dark-logo' and contains(@src,'http')]");

	public void WaitForCompanyLogo() {
		eutils.waitForElementVisible(companyLogo, 15);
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
