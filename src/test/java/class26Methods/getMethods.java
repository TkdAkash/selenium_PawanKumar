package class26Methods;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getMethods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
//		getMethods
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
//		String title = driver.getTitle();
//		System.out.println(title);
//		
//		String url = driver.getCurrentUrl();
//		System.out.println(url);
//		
//		String pageSourse = driver.getPageSource();
//		System.out.println(pageSourse);
		
		Thread.sleep(3000);
		WebElement ele = driver.findElement(By.linkText("OrangeHRM, Inc"));
		ele.click();
		
		Set<String> windowIDS = driver.getWindowHandles();
		
		System.out.println(windowIDS);
		

	}

}
