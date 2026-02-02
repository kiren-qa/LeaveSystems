package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DepartmentPage {
	
	private WebDriver driver;
	
	@FindBy(xpath = "//h4[normalize-space()='Department Section']")
	private WebElement heading;
	
	public DepartmentPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements( driver, this);
	}
	
	public String getheading() {
		return heading.getText();
	}

}
