package com.orangehrm.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.GeckoDriverInfo;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;


public class BaseClass {

	protected static Properties prop;
	protected WebDriver driver;
	
	@BeforeSuite
	public void loadConfig() throws IOException {
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);
		
	}
	
	
	@BeforeMethod
	public void setup() throws IOException{
		System.out.println("Setting up WebDriver for : "+this.getClass().getSimpleName());
		launchBrowser();
		configBrowser();
		staticWait(2);

	}
	
	private void launchBrowser() {
		String browser = prop.getProperty("browser");
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver(); 
		} else {
			throw new IllegalArgumentException("Browser Not Supported : " + browser);
		}
	}
	
		private void configBrowser() {
		int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
		driver.manage().window().maximize();
		
		try {
			driver.get(prop.getProperty("url"));
			
		} catch (Exception e) {
			System.out.println("Failed to Navigate to the URL : "+e.getMessage());
		}
		
	}
			
	@AfterMethod
	public void tearDown() {
		if (driver!=null) {
			try {
				driver.quit();
			} catch (Exception e) {
				System.out.println("Unabel to Quite this Driver : "+e.getMessage());
			}
		}
		
	}
	
//	static wait for pause
	public void staticWait(int seconds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
		
	}

}
