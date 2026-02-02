package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.qameta.allure.Step;

public class DashboardPage {

	private WebDriver driver;

	@FindBy(linkText = "Employee Section")
	private WebElement employeeSectionLink;
 
	@FindBy(linkText = "Department Section")
	private WebElement departmentSectionLink;

	@FindBy(linkText = "Leave Types")
	private WebElement leaveTypesLink;

	@FindBy(linkText = "Manage Leave")
	private WebElement manageLeaveLink;

	@FindBy(linkText = "Manage Admin")
	private WebElement manageAdminLink;

	@FindBy(xpath = "//h4[normalize-space()='ADMIN']")
	private WebElement adminDropdown;

	@FindBy(linkText = "Log Out")
	private WebElement logoutLink;

	public DashboardPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@Step("Navigation to Employee Section")
	public void gotoEmployeeSection() {
		employeeSectionLink.click();
	}

	@Step("Navigation to department section")
	public void gotoDepartmentSection() {
		departmentSectionLink.click();
	}

	@Step("Navigation to leave types Section")
	public void gotoLeavetypesSection() {
		leaveTypesLink.click();
	}

	@Step("Navigation to Manage Admin Section")
	public void goToManageAdminSection() {
		manageAdminLink.click();
	}

	@Step("Navigation to Manage Leave Section")
	public void goToManageLeaveSection() {
		manageLeaveLink.click();
	}

	@Step("Logout of the application")
	public void logout() {
		adminDropdown.click();
		logoutLink.click();
	}
}
