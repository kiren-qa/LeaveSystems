package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseClass;
import config.ConfigReader;
import io.qameta.allure.Description;
import pages.DashboardPage;
import pages.DepartmentPage;
import pages.LeaveTypesPage;
import pages.LoginPage;
import pages.ManageAdminPage;
import pages.ManageLeavePage;

public class NavigationTest extends BaseClass {

	@Test(priority = 3) 
	@Description("Verify navigation to Department, Leave Type, Manage leave and manage Admin Section")
	public void verifyNavigationToAllSections() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

		DashboardPage dashboardPage = new DashboardPage(driver);

		dashboardPage.gotoDepartmentSection();
		DepartmentPage departmentPage = new DepartmentPage(driver);
		Assert.assertNotNull(departmentPage.getheading(), "Department Section Heading is Null");

		dashboardPage.gotoLeavetypesSection();
		LeaveTypesPage leaveTypesPage = new LeaveTypesPage(driver);
		Assert.assertNotNull(leaveTypesPage.getHeading(), "Leave Types Section Heading is Null");

		dashboardPage.goToManageLeaveSection();
		ManageLeavePage leavePage = new ManageLeavePage(driver);
		Assert.assertNotNull(leavePage.getHeading(), "Leave Types Section Heading is Null");

		dashboardPage.goToManageAdminSection();
		ManageAdminPage adminPage = new ManageAdminPage(driver);
		Assert.assertNotNull(adminPage.getHeading(), "Manage Admin Section Heading is Null");
	}
}
