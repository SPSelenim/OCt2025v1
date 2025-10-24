package POMSearch;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class POMSearch1 {

	public WebDriver driver = null;
	public String first = "fname";
	public String last = "lname";
	public String QA = "//a[@name='QA']";

	public POMSearch1(WebDriver driver) {
		this.driver = driver;
	}

	public WebElement getFirst() {
		WebElement ele = null;
		ele = driver.findElement(By.id(first));
		return ele;
	}

	public WebElement getLast() {
		WebElement ele = null;
		ele = driver.findElement(By.id(last));
		return ele;
	}

	public WebElement getQA() {
		WebElement ele = null;
		ele = driver.findElement(By.xpath(QA));
		return ele;
	}

	public void SendFirstName(String FirstData) {
		try {
			Thread.sleep(1000);
			getFirst().clear();
			getFirst().sendKeys(FirstData);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public void SendLastName(String LastData) {
		try {
			Thread.sleep(1000);
			getLast().clear();
			getLast().sendKeys(LastData);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public void ClickQA() {
		try {
			Thread.sleep(1000);
			getQA().click();
			Thread.sleep(1000);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
