package class35DatePicker;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandelDatePicker2 {

	static void selectFutureDate(WebDriver driver, String m, String d, String y) {

//		select month
		WebElement Month = driver.findElement(By.xpath("//select[@data-handler='selectMonth']"));
		Select selectMonth = new Select(Month);
		selectMonth.selectByVisibleText(m);

//		select Year
		WebElement Year = driver.findElement(By.xpath("//select[@data-handler='selectYear']"));
		Select selectYear = new Select(Year);
		selectYear.selectByVisibleText(y);

		List<WebElement> currentDate = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody/tr/td/a"));

		for (WebElement ele : currentDate) {
			if (ele.getText().equals(d)) {
				ele.click();
			}
		}

	}
	
	
	public static void selectPastDate(WebDriver driver, String m, String d, String y) {
		
//		select month
		WebElement Month = driver.findElement(By.xpath("//select[@data-handler='selectMonth']"));
		Select selectMonth = new Select(Month);
		selectMonth.selectByVisibleText(m);

//		select Year
		WebElement Year = driver.findElement(By.xpath("//select[@data-handler='selectYear']"));
		Select selectYear = new Select(Year);
		selectYear.selectByVisibleText(y);

		List<WebElement> currentDate = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody/tr/td/a"));

		for (WebElement ele : currentDate) {
			if (ele.getText().equals(d)) {
				ele.click();
			}
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");

		driver.findElement(By.id("txtDate")).click();

		String m = "Dec";
		String y = "2024";
		String d = "19";

//		selectFutureDate(driver,m,d,y);
		selectPastDate(driver,m,d,y);
		
	}

}
