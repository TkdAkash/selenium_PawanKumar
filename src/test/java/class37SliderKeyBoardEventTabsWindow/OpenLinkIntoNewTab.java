package class37SliderKeyBoardEventTabsWindow;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import javax.naming.directory.DirContext;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OpenLinkIntoNewTab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/");
		
		Actions act = new Actions(driver);
		WebElement register = driver.findElement(By.linkText("Register"));
		
//		CTRL + click
		act.keyDown(Keys.CONTROL).click(register).keyUp(Keys.CONTROL).perform();
		
		List<String> windowList = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(windowList.get(1));
		
		WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement ele = myWait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("FirstName"))));
		ele.sendKeys("Akash");
		
		
		
		
		
	}

}
