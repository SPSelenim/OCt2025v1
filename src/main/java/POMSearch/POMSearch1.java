package POMSearch;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class POMSearch1 {

	public WebDriver driver = null;
	private final WebDriverWait wait;
	public String first = "fname";
	public String last = "lname";
	public String QA = "//a[@name='QA']";
	public String boldText = "//b";

	public POMSearch1(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public WebElement getFirst() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(first)));
	}

	public WebElement getLast() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(last)));
	}

	public WebElement getQA() {
		return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(QA)));
	}

	public WebElement getBold() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(boldText)));
	}

	public void SendFirstName(String FirstData) {
		WebElement firstName = getFirst();
		firstName.clear();
		firstName.sendKeys(FirstData);
	}

	public void SendLastName(String LastData) {
		WebElement lastName = getLast();
		lastName.clear();
		lastName.sendKeys(LastData);
	}

	public void ClickQA() {
		getQA().click();
		wait.until(ExpectedConditions.urlContains("QA.html"));
	}

	public String getBoldText() {
		return getBold().getText();
	}

}
