package Test;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.Msg91_Login_Page;

public class Msg91_Login_testNG extends BaseTest{ 

	@Test
	public void Msg91_Login() {

		getDriver().get("https://test.msg91.com/signin/");

		Msg91_Login_Page loginPage = new Msg91_Login_Page(getDriver());

		loginPage.ClickZohoButton();
		loginPage.EnterZohoEmail("kaustubh@whozzat.com");
		loginPage.ClickNextButton();
		loginPage.EnterPassword("Ironman@zoho");
		loginPage.ClickNextButton();
	}

}
