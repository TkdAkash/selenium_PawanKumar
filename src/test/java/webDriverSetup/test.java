package webDriverSetup;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
//		ChromeDriver driver = new ChromeDriver();
//		WebDriver driver = new ChromeDriver();  //upcasting 
//		driver.get("https://cognizantonline.sharepoint.com/sites/Be.Cognizant/SitePages/Home.aspx");
//		String actualTitle = driver.getTitle();
//		String expTitle = "Be.Cognizant - Home";
//		System.out.println(actualTitle);
//		if(actualTitle.equalsIgnoreCase(expTitle)) {
//			System.out.println("Passed");
//		}
//		else {
//			System.out.println("Failed");
//		}
//		Thread.sleep(5000);
////		driver.close();
//		driver.findElement(By.xpath("//div[text()='1C']")).click();
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(5000);
//		WebElement ele = driver.findElement(By.id("twotabsearchtextbox"));
//		ele.sendKeys("iPhone");
//		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Iphone");
		
//		TagName
//		List<WebElement> totalClass = driver.findElements(By.className("nav-li"));
//		System.out.println(totalClass.size());
		WebElement ek = driver.findElement(By.className("nav-li"));
		
	}

}
