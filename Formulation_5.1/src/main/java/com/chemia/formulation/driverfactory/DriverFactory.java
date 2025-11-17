package com.chemia.formulation.driverfactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import com.chemia.formulation.constants.Constants;

public class DriverFactory {

	public Properties prop;
	public WebDriver driver;
	public ChromeOptions ChromeOptions;
	public EdgeOptions EdgeOptions;

	public DriverFactory() {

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

	public WebDriver GetBrowser() {

		String BrowserName = prop.getProperty("browser");
		System.out.println("Application is running in " + BrowserName);

		switch (BrowserName.toLowerCase().trim()) {
		case "chrome":
			ChromeOptions copts = getChromeOptions();
			driver = new ChromeDriver(copts);
			break;

		case "edge":
			EdgeOptions eopts = getEdgeOptions();
			driver = new EdgeDriver(eopts);
			break;
		default:
			System.out.println("This " + BrowserName + " is invalid");
		}

		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		return driver;

	}

	public ChromeOptions getChromeOptions() {
		ChromeOptions = new ChromeOptions();

		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("credentials_enable_service", false);
		prefs.put("password_manager_enabled", false);
		ChromeOptions.setExperimentalOption("prefs", prefs);

		if (Boolean.parseBoolean(prop.getProperty("headless"))) {
			System.out.println("....Running in headless.....");
			ChromeOptions.addArguments("--headless");
		}
		if (Boolean.parseBoolean(prop.getProperty("incognito"))) {
			ChromeOptions.addArguments("--incognito");
		}

		return ChromeOptions;
	}

	public EdgeOptions getEdgeOptions() {

		EdgeOptions = new EdgeOptions();

		if (Boolean.parseBoolean(prop.getProperty("headless"))) {
			System.out.println("....Running in headless.....");
			EdgeOptions.addArguments("--headless");
		}
		if (Boolean.parseBoolean(prop.getProperty("incognito"))) {
			EdgeOptions.addArguments("--inPrivate");
		}
		return EdgeOptions;
	}

}
