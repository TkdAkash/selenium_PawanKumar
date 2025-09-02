package class38JavascriptExecutorAndScrollPageFileUpload;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutorConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
//		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		JavascriptExecutor js = driver;

//		set value to attribute
//		WebElement search = driver.findElement(By.id("small-searchterms"));
//		js.executeScript("arguments[0].setAttribute('value','Akash')", search);
//		js.executeScript("arguments[0].value='Akash Sharma';", search);
		
//		click
//		WebElement register = driver.findElement(By.linkText("Register"));
//		js.executeScript("arguments[0].click();", register);
		
		
//		Scroll ****************************
//		1) scrolll by pixel
//		js.executeScript("window.scrollBy(0,3000);");
//		System.out.println(js.executeScript("return window.pageYOffset"));
		
//		2) scroll to element
//		WebElement ele = driver.findElement(By.linkText("nopCommerce"));
//		js.executeScript("arguments[0].scrollIntoView();", ele);
//		System.out.println(js.executeScript("return window.pageYOffset"));
		
//		3) scroll to bottom
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
		
//		4) scroll to top
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		
		
	}

}
