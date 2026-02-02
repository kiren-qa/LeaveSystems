package tests;

import org.junit.Assert;
import org.testng.annotations.Test;
import base.BaseClass;
import config.ConfigReader;
import io.qameta.allure.Description;
import pages.LoginPage;

public class LoginTest extends BaseClass {

	@Test(priority = 1)
	@Description("verify that admin can login with valid credentials")
	public void verifyAdminLogin() {
		LoginPage loginPage = new LoginPage(driver);
		String user = ConfigReader.getProperty("username");
		String pass = ConfigReader.getProperty("password");
		String oldUrl = driver.getCurrentUrl();
		loginPage.login(user, pass);

		String newUrl = driver.getCurrentUrl();

		Assert.assertNotEquals(newUrl, oldUrl, "Login failed :URL did not change after login ");
	}
}
