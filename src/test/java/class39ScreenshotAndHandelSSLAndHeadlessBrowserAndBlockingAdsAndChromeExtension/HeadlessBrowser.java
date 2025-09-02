package class39ScreenshotAndHandelSSLAndHeadlessBrowserAndBlockingAdsAndChromeExtension;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessBrowser {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeOptions option = new ChromeOptions();
		option.addArguments("--headless=new");

		WebDriver driver = new ChromeDriver(option);

		driver.get("https://demo.nopcommerce.com/");

		Thread.sleep(5000);
		System.out.println("run");

	}

}
