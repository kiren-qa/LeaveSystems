package tests;

import org.testng.annotations.Test;
import base.BaseClass;
import config.ConfigReader;
import io.qameta.allure.Description;
import pages.LoginPage;
import utils.BrokenLinksChecker;

public class BrokenLinkTest extends BaseClass {

	@Test(priority = 4)
	@Description("Check the broken link for dashboard page")
	public void verifyBrokenLinks() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

		BrokenLinksChecker.checkBrokenLinks(driver);
	}

}
