package class33HandleTables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlePaginationTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://testautomationpractice.blogspot.com/");
		
//		getting total number of pages
		int totalNoOfPages = driver.findElements(By.xpath("//ul[@id='pagination']/li")).size();
		System.out.println(totalNoOfPages);
		
//		printing pages
		for(int i=1; i<=totalNoOfPages;i++) {
			
			if(i>1) {
				WebElement activePage = driver.findElement(By.xpath("//ul[@id='pagination']/li/a[text()='"+i+"']"));
				activePage.click();
				System.out.println("Printig page "+i+" data");
			}
			int totalNoRows = driver.findElements(By.xpath("//table[@id='productTable']//tbody/tr")).size();
			int totalNoColums = driver.findElements(By.xpath("//table[@id='productTable']//thead//th")).size();
			
			for(int r = 1;r<=totalNoRows;r++) {
				for(int c=1;c<=totalNoColums;c++) {
					String value = driver.findElement(By.xpath("//table[@id='productTable']//tbody/tr["+r+"]/td["+c+"]")).getText();
					System.out.print(value+"\t");
				}
				System.out.println();
			}
			
		}

	}

}
