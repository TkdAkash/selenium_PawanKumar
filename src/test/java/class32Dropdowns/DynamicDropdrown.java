package class32Dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicDropdrown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.google.com/");
		WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		driver.findElement(By.xpath("//textarea[@title='Search']")).sendKeys("Selenium");
//		Thread.sleep(5000);
		
		List<WebElement> listWait = myWait.until(ExpectedConditions.visibilityOfAllElements(driver.findElements(By.xpath("//ul[@role='listbox']/li//div[@class='wM6W7d']/span"))));
		System.out.println(listWait.size());
		for(WebElement l:listWait) {
			System.out.println(l.getText() );
		}
		
//		System.out.println(list.size());
		
		
	}

}
