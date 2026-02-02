package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeaveTypesPage {

	private WebDriver driver;

	@FindBy(tagName = "h4")
	private WebElement heading;

	public LeaveTypesPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String getHeading() {
		return heading.getText();
	}
}
