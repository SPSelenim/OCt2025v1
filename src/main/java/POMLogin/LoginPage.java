package POMLogin;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	private final WebDriver driver;
	private final WebDriverWait wait;

	private static final By LOGIN_SCREEN = By.id("loginScreen");
	private static final By USERNAME_FIELD = By.id("username");
	private static final By PASSWORD_FIELD = By.id("password");
	private static final By LOGIN_BUTTON = By.xpath("//div[@id='loginScreen']//button[text()='Login']");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public boolean isLoginScreenDisplayed() {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_SCREEN)).isDisplayed();
		} catch (org.openqa.selenium.TimeoutException e) {
			return false;
		}
	}

	public void enterUsername(String username) {
		WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_FIELD));
		usernameField.clear();
		usernameField.sendKeys(username);
	}

	public void enterPassword(String password) {
		WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD));
		passwordField.clear();
		passwordField.sendKeys(password);
	}

	public void clickLogin() {
		wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON)).click();
	}

	public void login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		clickLogin();
	}

}
