package ModuleLogin;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import POMLogin.LoginPage;
import POMLogin.WelcomePage;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * TC-LOGIN-001: Valid username and password redirect to Welcome Screen.
 * Category: Happy Path - Successful Login Redirect | Priority: P0
 */
public class Login_TC_LOGIN_001 {

	private static final String USERNAME = "demotest123";
	private static final String PASSWORD = "Password123";

	private WebDriver driver;

	@BeforeSuite
	public void setUp() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		Path appPath = Paths.get(System.getProperty("user.dir"), "demoApp", "FullStackQAMindsetv1.html");
		driver.get(appPath.toUri().toString());
		driver.manage().window().maximize();
	}

	@Test(description = "TC-LOGIN-001: Valid credentials redirect to Welcome Screen with category links")
	public void tcLogin001_validCredentials_redirectsToWelcomeScreen() {
		LoginPage loginPage = new LoginPage(driver);
		WelcomePage welcomePage = new WelcomePage(driver);

		Assert.assertTrue(loginPage.isLoginScreenDisplayed(),
				"Precondition failed: Login screen should be displayed before login");

		loginPage.login(USERNAME, PASSWORD);

		Assert.assertFalse(loginPage.isLoginScreenDisplayed(),
				"Login screen should be hidden after successful login");
		Assert.assertTrue(welcomePage.isWelcomeScreenDisplayed(),
				"Welcome screen should be displayed after successful login");
		Assert.assertEquals(welcomePage.getWelcomeHeadingText(), WelcomePage.WELCOME_HEADING,
				"Welcome screen heading should match expected text");
		Assert.assertTrue(welcomePage.areCategoryLinksVisible(),
				"All category links on the Welcome screen should be visible");
	}

	@AfterSuite
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
