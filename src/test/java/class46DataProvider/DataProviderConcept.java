package class46DataProvider;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderConcept {

	ChromeOptions options;
	WebDriver driver;
	WebDriverWait myWait;
	Alert alert;

	@BeforeClass
	public void setup() {
//		System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");

		// Set Chrome preferences
		Map<String, Object> chromePrefs = new HashMap();
		chromePrefs.put("credentials_enable_service", false);
		chromePrefs.put("profile.password_manager_enabled", false);
		chromePrefs.put("profile.password_manager_leak_detection", false); // This is key
		
		options = new ChromeOptions();
		options.addArguments("--start-maximized");
		options.setExperimentalOption("prefs", chromePrefs);
		
		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://tutorialsninja.com/demo/index.php");
		myWait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}

	@Test(dataProvider = "dp")
	public void testLogin(String email, String password) throws InterruptedException {
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.linkText("Login")).click();
		driver.findElement(By.id("input-email")).clear();
		driver.findElement(By.id("input-password")).clear();
		driver.findElement(By.id("input-email")).sendKeys(email);
		driver.findElement(By.id("input-password")).sendKeys(password);
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		Thread.sleep(5000);

		boolean status = driver.findElement(By.xpath("//h2[text()='My Account']")).isDisplayed();
		if (status == true) {
			driver.findElement(By.xpath("//span[text()='My Account']")).click();
			driver.findElement(By.linkText("Logout")).click();
			driver.findElement(By.linkText("Continue")).click();
			Assert.assertTrue(true);
			System.out.println("Passed");
		} else {
			Assert.fail();
		}
		
	}
	
	
	@AfterClass
	public void tear() {
		driver.close();
	}
	
	@DataProvider(name="dp", indices = {1,3})
	public Object loginData() {
		
		Object data[][] = {
				{"a@gmail.com","1"},
				{"asdf","1"},
				{"a124@gmail.com","1234"},
				{"abc1234dezyzf@gmail.com","1234"},
				{"asdzxcvf@gmail.com","1234"},
				{"kjhgfds@gmail.com","1234"}
				
		};
		
		return data;
	}
	

}
