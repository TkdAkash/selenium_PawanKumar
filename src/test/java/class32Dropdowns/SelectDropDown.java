package class32Dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://testautomationpractice.blogspot.com/");

		WebElement countryDropdownEle = driver.findElement(By.id("country"));
		
		Select countrySelect = new Select(countryDropdownEle);
//		countrySelect.selectByVisibleText("India");
//		countrySelect.selectByValue("india");
//		countrySelect.selectByIndex(1);
		
//		Capture all the option from dorpdown
		 List<WebElement> listOfCountries = countrySelect.getOptions();
		 
		 System.out.println(listOfCountries.size());
		 
//		 print all countried using for loop
//		 for(int i=0; i<listOfCountries.size(); i++) { 
//			 System.out.println(listOfCountries.get(i).getText());
//		 }
		
//		 Enchanced for loop
		 for( WebElement li :listOfCountries) {
			 System.out.println(li.getText());
		 }
		 
		
		
		
		
	}

}
