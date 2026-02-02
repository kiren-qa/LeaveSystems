package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseClass;
import config.ConfigReader;
import io.qameta.allure.Description;
import pages.DashboardPage;
import pages.LoginPage;

public class LogoutTest extends BaseClass {

	@Test(priority = 5)
	@Description("Verify that admin can logout successfully")
	public void verifyLogout() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

		DashboardPage dashboardPage = new DashboardPage(driver);

		dashboardPage.logout();

		String expectedurl = ConfigReader.getProperty("url");
		String actualurl = driver.getCurrentUrl();
		Assert.assertEquals(expectedurl, actualurl, "Logout failed : current url does not match");
	}
}
