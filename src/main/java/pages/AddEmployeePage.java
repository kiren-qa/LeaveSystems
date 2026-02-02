package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import io.qameta.allure.Step;

public class AddEmployeePage {

	private WebDriver driver;

	@FindBy(name = "empcode")
	private WebElement employeeField;

	@FindBy(name = "firstname")
	private WebElement firstNameField;

	@FindBy(name = "lastname")
	private WebElement lastNameField;

	@FindBy(name = "email")
	private WebElement emailField;

	@FindBy(name = "department")
	private WebElement departmentDropdown;

	@FindBy(name = "gender")
	private WebElement genderDropdown;

	@FindBy(name = "dob")
	private WebElement dobField;

	@FindBy(name = "mobileno")
	private WebElement contactNumberField;

	@FindBy(name = "country")
	private WebElement countryField;

	@FindBy(name = "address")
	private WebElement addressField;

	@FindBy(name = "city")
	private WebElement cityField;

	@FindBy(name = "password")
	private WebElement passwordField;

	@FindBy(name = "confirmPassword")
	private WebElement confirmPasswordField;

	@FindBy(xpath = "//button[contains(text(),'PROCEED')]")
	private WebElement proceedButton;

	public AddEmployeePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@Step("Adding new employee with ID{employeeId}")
	public void addEmployee(String employeeId, String firstName, String lastName, String email, String department,
			String gender, String dob, String contact, String country, String address, String city, String password,
			String confirmPassword) {

		employeeField.clear();
		employeeField.sendKeys(employeeId);

		firstNameField.clear();
		firstNameField.sendKeys(firstName);

		lastNameField.clear();
		lastNameField.sendKeys(lastName);

		emailField.clear();
		emailField.sendKeys(email);

		Select deptSelect = new Select(departmentDropdown);
		deptSelect.selectByVisibleText(department);

		Select genderSelect = new Select(genderDropdown);
		genderSelect.selectByVisibleText(gender);

		dobField.clear();
		dobField.sendKeys(dob);

		contactNumberField.clear();
		contactNumberField.sendKeys(dob);

		countryField.clear();
		countryField.sendKeys(contact);

		addressField.clear();
		addressField.sendKeys(address);

		cityField.clear();
		cityField.sendKeys(city);

		passwordField.clear();
		passwordField.sendKeys(password);

		confirmPasswordField.clear();
		confirmPasswordField.sendKeys(confirmPassword);

		proceedButton.click();

	}
}
