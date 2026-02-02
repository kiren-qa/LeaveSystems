package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.qameta.allure.Step;

public class EmployeeSectionPage {

	private WebDriver driver;

	@FindBy(xpath = "//a[contains(text(),'Add New Employee')]")
	private WebElement addNewEmployeeButton;

	@FindBy(xpath = "//table//tbody/tr")
	private List<WebElement> tablerows;

	public EmployeeSectionPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@Step("Clicking on Add New Employee Button")
	public void clickAddNewEmployee() {
		addNewEmployeeButton.click();
	}

	@Step("Checj if employee with ID {employeeID} is present")
	public boolean isEmployeePresent(String employeeID) {
		boolean found = false;
		for (int i = 0; i < tablerows.size(); i++) {
			WebElement row = tablerows.get(i);
			List<WebElement> cols = row.findElements(By.tagName("td"));
			if (cols.size() > 1) {
				String idText = cols.get(i).getText().trim();
				if (idText.equalsIgnoreCase(employeeID)) {
					found = true;
					break;
				}
			}
		}
		return found;
	}

}
