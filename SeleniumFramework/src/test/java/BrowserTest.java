import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BrowserTest 
{
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://test.msg91.com/signin/");
		
		WebElement Zohobutton = driver.findElement(By.className("btn-zoho"));
		Zohobutton.click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement loginField = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(By.id("login_id"))
		);
		loginField.sendKeys("kaustubh@whozzat.com");
		
		
		WebElement NextButton = driver.findElement(By.id("nextbtn"));
		NextButton.click();
		
		WebElement Password = wait.until(
			 ExpectedConditions.visibilityOfElementLocated(By.id("password"))
		);
		Password.sendKeys("Ironman@zoho");
		
		WebElement SignInbutton = driver.findElement(By.id("nextbtn"));
		SignInbutton.click();
		
		Thread.sleep(30000);
		
		driver.close();
		driver.quit();
	}
}
