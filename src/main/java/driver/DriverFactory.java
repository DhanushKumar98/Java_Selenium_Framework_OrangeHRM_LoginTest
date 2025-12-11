package driver;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
	
	public static WebDriver initDriver(String browser) {
		WebDriver driver;
		if(browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}else if(browser.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();	
		}else if(browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}else {
			throw new RuntimeException("Unsupported browser: "+ browser);
		}
		driver.manage().window().maximize();
		
		  // ====== CAPTURE BROWSER DETAILS ======
		Capabilities caps = ((RemoteWebDriver)driver).getCapabilities();
		String browserName = caps.getBrowserName();
		String browserVersion = caps.getBrowserVersion();
		
		System.setProperty("browserName",browserName);
		System.setProperty("browserVersion", browserVersion);
		//---------------------------------------------------------------------	
		tlDriver.set(driver);
		return getDriver();
	}
	
	public static WebDriver getDriver() {
		return tlDriver.get();
	}
	
	
	public static void quitDriver() {
		if(tlDriver.get() !=null) {
			tlDriver.get().quit();
			tlDriver.remove();
		}
	}
	
	

}
