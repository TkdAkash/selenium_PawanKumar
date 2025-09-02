package class25Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpaths {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/");
		
//		xpath with single operators
//		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("");
//		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		
//		xpath with multiple operators
//		driver.findElement(By.xpath("\"//input[@id='small-searchterms'][@type='text']\""));
		
//		inner text
//		driver.findElement(By.xpath("//a[text()='Register']")).click();

//		xpath with contains
//		driver.findElement(By.xpath("//input[contains(@id,'small-searchterms')]")).sendKeys("tshirt");
//		driver.findElement(By.xpath("//button[contains(text(),'Search')]")).click();
		driver.findElement(By.xpath("//button[contains(.,'Search')]")).click();
		
//		xpath with starts-with
//		driver.findElement(By.xpath("//button[starts-with(text(),'Search')]")).click();
	}

}
