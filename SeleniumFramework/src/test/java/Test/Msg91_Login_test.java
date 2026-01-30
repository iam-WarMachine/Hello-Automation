package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pages.Msg91_Login_Page;

public class Msg91_Login_test {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://test.msg91.com/signin/");

        Msg91_Login_Page loginPage = new Msg91_Login_Page(driver);

        loginPage.ClickZohoButton();
        loginPage.EnterZohoEmail("kaustubh@whozzat.com");
        loginPage.ClickNextButton();
        loginPage.EnterPassword("Ironman@zoho");
        loginPage.ClickNextButton();

        Thread.sleep(30000);

        driver.close();
        driver.quit();
    }
}
