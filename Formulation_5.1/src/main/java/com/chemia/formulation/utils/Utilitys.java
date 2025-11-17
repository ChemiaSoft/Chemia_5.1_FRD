package com.chemia.formulation.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.chemia.formulation.constants.Constants;

public class Utilitys {

	public static WebDriver driver;
	public WebDriverWait wait;
	public Properties prop;

	public Utilitys(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
			prop = new Properties();
//			FileInputStream ip = new FileInputStream(
//					System.getProperty("user.dir") + "/src/test/resources/properties/config.properties");
			FileInputStream ip = new FileInputStream(Constants.Proparties_file);
			prop.load(ip);

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static String Date() {

		DateTimeFormatter date = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH:mm:ss");
		LocalDateTime dateNow = LocalDateTime.now();
		return dateNow.format(date).toString().replaceAll("[-:]", "_");

	}

	public static String ScreenShortbase64() {
		String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
		return base64Screenshot;
	}

	public static String ScreenShort(String MethodName) {
		File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		String path = Constants.ScreenShort_Foldar + "_" + MethodName + "-" + Date() + ".png";
		File destination = new File(path);
		try {
			FileHandler.copy(srcFile, destination);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return path;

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
 */
