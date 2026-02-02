package base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import config.ConfigReader;
import io.qameta.allure.Step;

public class BaseClass {

	protected WebDriver driver;

	@BeforeMethod
	@Step("Setting up the browser")
	public void setUp() {

		String browser = ConfigReader.getProperty("browser");
		String driverPath = ConfigReader.getProperty("driverPath");
		String url = ConfigReader.getProperty("url");

		if (browser != null && browser.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", driverPath);
			ChromeOptions options = new ChromeOptions();
			options.addArguments("---disable-notification");
			driver = new ChromeDriver(options);
		} else {
			throw new RuntimeException("Only Chrome browser is supported in this project");
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
	}

	@AfterMethod
	@Step("Tearing down the browser")
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
