package com.chemia.formulation.utils;

import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;

public class JavaScriptAndActionsUtils {

	private JavascriptExecutor js;
	private Actions ac;

	public JavaScriptAndActionsUtils(WebDriver driver) {
		js = (JavascriptExecutor) driver;
		this.ac = new Actions(driver);

	}

	// Java script executar codes

	public void doJsClick(WebElement element) {
		// scrollIntoView(element);
		try {
			scrollIntoViewCenter(element);
			js.executeScript("arguments[0].click();", element);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public void setBrowerSize(int size) {
		js.executeScript("document.body.style.zoom='" + size + "%'");
	}

	public void scrollIntoView(WebElement element) {
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public void scrollIntoViewCenter(WebElement element) {
		js.executeScript("arguments[0].scrollIntoView({ behavior: 'smooth', block: 'center'});", element);
	}

	public String doGetText(WebElement element) {
		return js.executeScript("return arguments[0].value;", element).toString();
	}

	public String getPageTitle() {
		return js.executeScript("return document.title;").toString();
	}

	public String getPageURL() {
		return js.executeScript("return document.URL;").toString();
	}

	public String getPageInnerText() {
		return js.executeScript("return document.documentElement.innerText;").toString();
	}

	public void goBackWithJS() {
		js.executeScript("history.go(-1)");
	}

	public void scrollPageDown() {
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}

	public void scrollPageUp() {
		js.executeScript("window.scrollTo(0,0);");
	}

	public void goForwardWithJS() {
		js.executeScript("history.go(1)");
	}

	public void pageRefreshWithJS() {
		js.executeScript("history.go(0)");
		// js.executeScript("location.reload();");
	}

	// Actions class Executer code

	public void DoMouseHoverclick(WebElement element) {
		scrollIntoView(element);
		ac.moveToElement(element).click().build().perform();

	}

	public void DoMouseHover(WebElement element) {
		ac.moveToElement(element).build().perform();

	}

	public void ActionDoClick(WebElement element) {
		ac.click().build().perform();
	}

}
