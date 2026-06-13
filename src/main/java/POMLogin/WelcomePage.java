package POMLogin;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WelcomePage {

	public static final String WELCOME_HEADING = "Welcome to FullStack QA Mindset";
	public static final int EXPECTED_CATEGORY_LINK_COUNT = 10;

	private final WebDriver driver;
	private final WebDriverWait wait;

	private static final By HOME_SCREEN = By.id("homeScreen");
	private static final By WELCOME_HEADING_LOCATOR = By.xpath(
			"//div[@id='homeScreen']//h2[normalize-space()='Welcome to FullStack QA Mindset']");
	private static final By CATEGORY_LINKS = By.cssSelector("#homeScreen .link-list a");

	public WelcomePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public boolean isWelcomeScreenDisplayed() {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(HOME_SCREEN)).isDisplayed();
		} catch (org.openqa.selenium.TimeoutException e) {
			return false;
		}
	}

	public String getWelcomeHeadingText() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(WELCOME_HEADING_LOCATOR)).getText().trim();
	}

	public List<WebElement> getCategoryLinks() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(HOME_SCREEN));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(CATEGORY_LINKS));
	}

	public boolean areCategoryLinksVisible() {
		List<WebElement> links = getCategoryLinks();
		if (links.size() != EXPECTED_CATEGORY_LINK_COUNT) {
			return false;
		}
		for (WebElement link : links) {
			if (!link.isDisplayed()) {
				return false;
			}
		}
		return true;
	}

}
