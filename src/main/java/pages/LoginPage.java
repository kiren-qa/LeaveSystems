package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.qameta.allure.Step;

public class LoginPage {

	private WebDriver driver;

	@FindBy(name = "username")
	private WebElement usernameField;

	@FindBy(name = "password")
	private WebElement passwordField;

	@FindBy(name = "signin")
	private WebElement submitButton;

	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@Step("Login with username and password{user}")
	public void login(String user, String password) {
		usernameField.clear();
		usernameField.sendKeys(user);
		passwordField.clear();
		passwordField.sendKeys(password);
		
		submitButton.click();
	}
}
