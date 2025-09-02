package class26Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();

		driver.findElement(By.linkText("Register")).click();
//		WebElement logo = driver.findElement(By.cssSelector("img[alt='nopCommerce demo store']"));
//		System.out.println(logo.isDisplayed());
		
		System.out.println(driver.findElement(By.id("FirstName")).isEnabled());
		
	}

}
