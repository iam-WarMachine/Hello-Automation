package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Msg91_Login_Page 
{
	WebDriver driver = null;

	public Msg91_Login_Page(WebDriver driver)
	{
		this.driver = driver;
	}


	By Zoho_login_button = By.className("btn-zoho");

	By Zoho_login_email = By.id("login_id");

	By Zoho_login_Next_button = By.id("nextbtn");

	By Zoho_login_password = By.id("password");


	public void ClickZohoButton() 
	{
		driver.findElement(Zoho_login_button).click();
	}

	public void EnterZohoEmail(String email)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement loginField = wait.until(ExpectedConditions.visibilityOfElementLocated(Zoho_login_email));
		loginField.sendKeys(email);
	}

	public void ClickNextButton() 
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		// Wait for overlay to disappear if present
		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".load-bg.fade.load-fade")));
		} catch (Exception e) {
			// Ignore if overlay is not present
		}
		driver.findElement(Zoho_login_Next_button).click();
	}

	public void EnterPassword(String pwd)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(Zoho_login_password));
		passwordField.sendKeys(pwd);
	}


}