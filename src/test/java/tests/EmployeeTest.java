package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseClass;
import io.qameta.allure.Description;
import pages.AddEmployeePage;
import pages.DashboardPage;
import pages.EmployeeSectionPage;
import pages.LoginPage;
import utils.ExcelUtilis;

public class EmployeeTest extends BaseClass {

	@DataProvider(name = "EmployeeData")
	public Object[][] employeeData() {
		String path = System.getProperty("user.dir")
				+ "C:\\Users\\Lenovo\\eclipse-workspace\\LeaveSystem\\target\\TestData\\EmployeeData.xlsx";

		return ExcelUtilis.readExcelData(path);
	}

	@Test(dataProvider = "employeeData", priority = 2)
	@Description("Add a new employee and verify it appears in the employee List")
	public void addEmployeeTest(String employeeid, String firstName, String lastName, String email, String department,
			String gender, String dob, String contact, String country, String address, String city, String password,
			String confirmPassword) {
		LoginPage loginPage = new LoginPage(driver);
		DashboardPage dashboard = new DashboardPage(driver);
		EmployeeSectionPage employeeSectionPage = new EmployeeSectionPage(driver);
		employeeSectionPage.clickAddNewEmployee();
		AddEmployeePage addEmployeePage = new AddEmployeePage(driver);
		addEmployeePage.addEmployee(employeeid, firstName, lastName, email, department, gender, dob, contact, country,
				address, city, password, confirmPassword);

		dashboard.gotoEmployeeSection();
		boolean isPresent = employeeSectionPage.isEmployeePresent(employeeid);
		Assert.assertTrue(isPresent, "Employee with ID" + employeeid + "was not found in this list");
	}

}
