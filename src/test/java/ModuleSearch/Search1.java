package ModuleSearch;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import POMSearch.POMSearch1;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Search1 {
	public WebDriver driver = null;

	@BeforeSuite
	public void tearUp() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("file:///D:/SeleniumAutomation/05DemoApps/demo.html");
		driver.manage().window().maximize();

	}

	@Test
	public void TestCase1() {

		try {

			POMSearch1 ss=new POMSearch1(driver);
			ss.SendFirstName("Diwali");
			ss.SendLastName("Happy");
			ss.ClickQA();
			String strActual=driver.findElement(By.xpath("//b")).getText();
			System.out.println("PRINTTED : "+strActual);
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@AfterSuite
	public void tearDown() {
		driver.quit();
	}

}
