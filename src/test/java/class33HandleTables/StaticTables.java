package class33HandleTables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");

		driver.findElement(By.cssSelector("table[name='BookTable']"));
		int noOfRows = driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr")).size();
		System.out.println(noOfRows);
		int noOfCoulum = driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr/th")).size();
		System.out.println(noOfCoulum);

		
		 for(int i=2; i<=noOfRows;i++) {
		  
		  for(int j=1; j<=noOfCoulum;j++) {
		  System.out.print(driver.findElement(By.xpath(
		  "//table[@name='BookTable']//tr["+i+"]//td["+j+"]")).getText()+"\t"); }
		  System.out.println();
		  
		  }
		 

//		Print book whose author is mukesh
		/*
		for (int i = 2; i <= noOfRows; i++) {
			for (int j = 1; j <= 2; j++) {
				WebElement ele = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + i + "]//td[" + j + "]"));
				
				if(ele.getText().equalsIgnoreCase("Mukesh")) {
					j = j-1;
					System.out.println(driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + i + "]//td[" + j + "]")).getText());
					j = j+2;
				}
			}

		}
		*/
		
//		OR
		
//		for(int i=2; i<= noOfRows;i++) {
//			String authorName = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + i + "]//td[2]")).getText();
//			if(authorName.equalsIgnoreCase("Mukesh")) {
//				System.out.println(driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + i + "]//td[1]")).getText());
//			}
//			
//		}

	}

}
