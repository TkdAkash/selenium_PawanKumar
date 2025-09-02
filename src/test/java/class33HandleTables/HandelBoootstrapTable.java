package class33HandleTables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandelBoootstrapTable {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		Thread.sleep(5000);
		
//		getting number of records
//		String recordsString = driver.findElement(By.xpath("//span[contains(text(),'Records')]")).getText();
//		int record = Integer.parseInt(recordsString.substring(recordsString.indexOf("C")+1,recordsString.indexOf(")")));
//		System.out.println(record);
		int totalNoOfRows = driver.findElements(By.xpath("//div[@class='orangehrm-container']//div[@class='oxd-table-body']/div")).size();
		System.out.println(totalNoOfRows);
		System.out.println(driver.findElement(By.xpath("//div[@class='orangehrm-container']//div[@class='oxd-table-body']/div[1]/div/div[2]/div")).getText());
		
		for(int i=1;i<=totalNoOfRows;i++) {
			String username = driver.findElement(By.xpath("//div[@class='orangehrm-container']//div[@class='oxd-table-body']/div["+i+"]/div/div[2]/div")).getText();
			String userRole = driver.findElement(By.xpath("//div[@class='orangehrm-container']//div[@class='oxd-table-body']/div["+i+"]/div/div[3]/div")).getText();
			
			System.out.println(username+"\t"+userRole);
			
		}
		
	
	}

}
