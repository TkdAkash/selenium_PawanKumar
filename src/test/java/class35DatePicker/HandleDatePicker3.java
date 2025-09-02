package class35DatePicker;

import java.time.Duration;
import java.time.Month;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleDatePicker3 {

	static Month convertMonth(String month) {
		
		HashMap<String, Month> monthMap = new HashMap<String, Month>();
		monthMap.put("Jan", Month.JANUARY);
		monthMap.put("Feb", Month.FEBRUARY);
		monthMap.put("Jan", Month.MARCH);
		monthMap.put("Jan", Month.APRIL);
		monthMap.put("Jan", Month.MAY);
		monthMap.put("Jan", Month.JUNE);
		monthMap.put("Jan", Month.JULY);
		monthMap.put("Jan", Month.AUGUST);
		monthMap.put("Jan", Month.SEPTEMBER);
		monthMap.put("Jan", Month.OCTOBER);
		monthMap.put("Jan", Month.NOVEMBER);
		monthMap.put("Jan", Month.DECEMBER);
		
		Month vmonth = monthMap.get(month);
		
		if (vmonth == null) {
			System.out.println("Invalid Month...");
		}
		
		return vmonth;
	}
	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");

		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id='start-date']")).sendKeys("19122000");

		String requireMonth = "Dec";
		String requiredYear = "2024";
		String requiredDay = "19";
		
		
		
//		WebElement currentYear ;
//		WebElement currentMonth;
		/*
		
		while(true) {
			
			String displayMonth =
			
			Month expectedMonth = 	convertMonth(requireMonth);
			Month curentMonth = 	convertMonth(displayMonth);
			
			int result = expectedMonth.compareTo(curentMonth);
			
			=0 equal
			<0 past month
			>0 future month
					
			
			if(result < 0 ) {
				click back arrow
			}
			else if(result >0) {
				click farward arrow
			}
			else {
				break;
			}
			
		}
		
//		selecing date
		List<WebElement> = currentDate
				
		for(WebElement ele:currentDate) {
			if(ele.getText().equals(requiredDay)) {
				ele.click();
			}
		}
		*/
		
		
		
	}

}
