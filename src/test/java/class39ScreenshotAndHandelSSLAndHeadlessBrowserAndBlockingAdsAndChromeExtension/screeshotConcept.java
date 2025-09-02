package class39ScreenshotAndHandelSSLAndHeadlessBrowserAndBlockingAdsAndChromeExtension;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class screeshotConcept {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/");
		
		Thread.sleep(5000);
		
//		1) full page screenshot
		/*
		TakesScreenshot ts =(TakesScreenshot)driver;
		File sourseFile = ts.getScreenshotAs(OutputType.FILE);
		File targetFile = new File(System.getProperty("user.dir")+"\\screenshots\\fullPage.png");
		sourseFile.renameTo(targetFile);
		*/
		
//		2)specific are of page
		WebElement featureProduct = driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
		File sourceFile = featureProduct.getScreenshotAs(OutputType.FILE);
		File targetFile = new File(System.getProperty("user.dir")+"\\screenshots\\featureProduct.png");
		sourceFile.renameTo(targetFile);
		
	}
}
