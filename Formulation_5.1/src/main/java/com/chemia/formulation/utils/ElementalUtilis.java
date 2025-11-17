package com.chemia.formulation.utils;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.chemia.formulation.pages.LandingDashboardPage;

public class ElementalUtilis {

	private WebDriver driver;
	private WebDriverWait wait;
	private LandingDashboardPage land;
	

	public ElementalUtilis(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	}
	
	public void waitForElementInVisible(By xpath) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(xpath));	
	}
	
	public WebElement waitForElementVisible(By xpath, int timeOut) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(xpath));
	}

	public WebElement waitForElementPresence(By path, int timeOut) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.presenceOfElementLocated(path));
	}
	
	

	// using By option
	public WebElement waitForElementClickable(By path, int timeOut) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.elementToBeClickable(path));
	}

	// Using Web element
	public WebElement waitForElementClickable(WebElement path, int timeOut) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.elementToBeClickable(path));
	}

	public void doclick(WebElement element) {

		try {
			element.click();
		} catch (Exception e) {
			System.out.println("Element is not displayed : " + element);
		}

	}

	public void DoClear(WebElement element) {
		element.clear();
	}

	public String doGetAttributeValue(WebElement element, String text) {
		return element.getAttribute(text);
	}

	public void DoSendkeys(WebElement element, String Data) {
		element.clear();
		element.sendKeys(Data);
	}

	public void DoRefresh() {
		driver.navigate().refresh();
	}

	public boolean isElementDisplayed(WebElement element) {

		try {
			return element.isDisplayed();
		} catch (NoSuchElementException e) {
			// System.out.println("Element is not displayed : " + element);
			return false;
		}
	}

	public boolean isElementDisplayed(By byPath) {

		try {
			return driver.findElement(byPath).isDisplayed();
		} catch (NoSuchElementException e) {
			// System.out.println("Element is not displayed : " + element);
			return false;
		}
	}

	public String GetText(WebElement element) {
		String eleText = element.getText().trim();
		if (eleText != null) {
			return eleText;
		} else {
			System.out.println("Element text is null:" + eleText);
			return null;
		}
	}

	public void Uploadfile(String Path) throws Exception {

		Robot robot = new Robot();
		File filePath = new File(Path);
		String absolutePath = filePath.getAbsolutePath();

		StringSelection stringSelection = new StringSelection(absolutePath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		robot.delay(1500);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		robot.delay(1000);

	}

	public void uploadfiles(WebElement element, String Path) {

		File filePath = new File(Path);
		String absolutePath = filePath.getAbsolutePath();
		element.sendKeys(absolutePath);

	}

	public void refresh() throws Exception {

		driver.navigate().refresh();
		Thread.sleep(2000);
	}

	public void clear(WebElement element) {

		element.clear();

	}

	public void WaitfortheFrameandswitchtofram(By frameElement, int i) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(i));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));


	}

	public void doSwitchToDefaultContent() {

		driver.switchTo().defaultContent();

	}

}
