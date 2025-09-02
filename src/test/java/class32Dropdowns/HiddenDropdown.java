package class32Dropdowns;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		
		driver.findElement(By.xpath("//span[text()='PIM']")).click();
		
		driver.findElement(By.xpath("//label[text()='Job Title']/../../div[2]//i")).click();
//		driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Account Assistant']")).click();
		
		
		List<WebElement> list = driver.findElements(By.xpath("//div[@role='listbox']//span"));
		Thread.sleep(5000);
		System.out.println(list.size());
//		
		for(WebElement el:list) {
			System.out.println(el.getText());
		}
		
//		
		
//		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
//		Set<String> windowIds = driver.getWindowHandles();
//		List<String> listOfIds = new ArrayList<String>(windowIds);
//		String parentId = listOfIds.get(0);
//		String childId = listOfIds.get(1);
//		
		
//		
//		driver.switchTo().window(childId);
		

	}

}
