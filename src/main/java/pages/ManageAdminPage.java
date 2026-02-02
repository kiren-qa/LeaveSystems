package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
 
public class ManageAdminPage {
	
	private WebDriver driver;
	
	@FindBy(xpath = "//span[normalize-space()='Manage Admin']")
	private WebElement heading;
	
	public ManageAdminPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements( driver, this);
	}
	
	public String getHeading() {
		return heading.getText();
	}

}
