package class24CssSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
//		tag id
//		driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("iphone");
//		driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("iphone");

//		tag className
//		driver.findElement(By.cssSelector(".search-box-text")).sendKeys("Samsung");
		
//		tag attribute
//		driver.findElement(By.cssSelector("input[placeholder=\"Search store\"]")).sendKeys("T-shrt");
		
//		tag className attribute 
		driver.findElement(By.cssSelector("input.search-box-text[placeholder=\"Search store\"]")).sendKeys("iphone");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
	}

}
