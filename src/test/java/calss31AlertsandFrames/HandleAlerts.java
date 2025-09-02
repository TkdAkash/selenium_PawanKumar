package calss31AlertsandFrames;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleAlerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

//		1) Normal click on OK button
		/*
		 * driver.findElement(By.
		 * xpath("//button[normalize-space()='Click for JS Alert']")).click();
		 * Thread.sleep(3000); Alert myAlert = driver.switchTo().alert();
		 * myAlert.accept();
		 */

//		2)Confirmation Alert window contain both ok and cancel
		/*
		 * driver.findElement(By.
		 * xpath("//button[normalize-space()='Click for JS Confirm']")).click(); //
		 * driver.switchTo().alert().accept(); //closes alert window with Ok button
		 * driver.switchTo().alert().dismiss(); //closes alert window with cancel button
		 */

//		3)Prompt alert
		/*
		 * driver.findElement(By.
		 * xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		 * Thread.sleep(3000); Alert myalert = driver.switchTo().alert();
		 * System.out.println(myalert.getText()); myalert.sendKeys("Akash");
		 * myalert.accept();
		 * 
		 */

//		4) alert with waitcommand
//		WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(15));
//		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
//		Alert myAlert = myWait.until(ExpectedConditions.alertIsPresent());
//		myAlert.accept();

//		alert with webdriver wait and try catch
		try {
			WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(15));
			driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
			Alert al = myWait.until(ExpectedConditions.alertIsPresent());
			al.accept();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e);
		}

	}

}
