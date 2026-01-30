package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseTest {

	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static WebDriver getDriver() {
		return driver.get();

	}

	@Parameters("BrowserName")
	@BeforeTest
	public void setup(String BrowserName) {
		System.out.println(BrowserName);

		WebDriver localDriver = null;

		if (BrowserName.equalsIgnoreCase("Chrome"))
			localDriver = new ChromeDriver();

		else if (BrowserName.equalsIgnoreCase("Firefox"))
			localDriver = new FirefoxDriver();

		else if (BrowserName.equalsIgnoreCase("IE"))
			localDriver = new InternetExplorerDriver();

		else {
			throw new RuntimeException("Invalid Browser" +BrowserName);
		}

		driver.set(localDriver);
	}

	@AfterTest(alwaysRun = true)
	public void afterTest() {

		if (getDriver() != null) {
			getDriver().quit();   // closes full browser
			driver.remove();      // clears ThreadLocal (VERY IMPORTANT)
		}
	}
}
