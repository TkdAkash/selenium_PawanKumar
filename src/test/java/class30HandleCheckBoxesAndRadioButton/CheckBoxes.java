package class30HandleCheckBoxesAndRadioButton;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckBoxes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.findElement(By.id("sunday")).click();
		List<WebElement> elements = driver.findElements(By.xpath("//label[text()='Days:']/parent::div/div/input"));
		myWait.until(ExpectedConditions.visibilityOfAllElements(elements));

		//also we can use below ways
//		List<WebElement> mylist = myWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//label[text()='Days:']/parent::div/div/input")));
		
		
//		System.out.println(elements.size());
		
//		for loop
		/*
		for(int i=1; i<elements.size();i++) {
			
			elements.get(i).click();
			
		}
		*/
		
//		Echanced for loop
		/*
		for(WebElement el:elements) {
//			System.out.println(el.getSize());
			if(el.isSelected()) {
				continue;
			}
			el.click();
		}
		*/

//		select last 3 checkboxes
//		starting index= total no check boxes - total no of boxes you want to select
//		7-3=4
//		for(int i=4;i<elements.size();i++) {
//			elements.get(i).click();
//		}
		
//		select first few
//		7-3=4
//		for(int i=0;i<4;i++) {
//			elements.get(i).click();
//		}
		
		
	}

}
