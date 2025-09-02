package class29NavigationalCommand;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandelBrowserWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		Set<String> WindowIds= driver.getWindowHandles();
		
//		Approach 1
		/*
//		List<String> windowList = new ArrayList<String>(driver.getWindowHandles());
		List<String> windowList = new ArrayList<String>(WindowIds);
		String parentId = windowList.get(0);
		String chindId = windowList.get(1);
		System.out.println(driver.getTitle());
//		Swith to
		driver.switchTo().window(chindId);
		System.out.println(driver.getTitle());
		
		*/
		
//		Approach 2 ---> more than 3 windows
//		enchanced fo loop
		for(String ids:WindowIds) {
			String title = driver.switchTo().window(ids).getTitle();
			
			System.out.println(title);
		}
		 
		
		
		

	}

}
