package class35DatePicker;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleDatePicker1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");

		driver.findElement(By.id("datepicker")).click();

		String requiredMonth = "December";
		String requiredYear = "2025";
		String requiredDay = "19";

		while (true) {

			String displayMonth = driver.findElement(By.cssSelector("span[class='ui-datepicker-month']")).getText();
			String displayYear = driver.findElement(By.cssSelector("span[class='ui-datepicker-year']")).getText();
			
			if(displayMonth.equals(requiredMonth) && displayYear.equals(requiredYear)) {
				break;
			}
			
			driver.findElement(By.xpath("//span[text()='Next']")).click();
			
		}

		List<WebElement> diaplayedLisOfDays = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td/a")); 
		
		for(WebElement l:diaplayedLisOfDays) {
			if(l.getText().equals(requiredDay)) {
				l.click();
				break;
			}
			
		}
		
	}
}
