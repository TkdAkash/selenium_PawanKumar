package class39ScreenshotAndHandelSSLAndHeadlessBrowserAndBlockingAdsAndChromeExtension;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RunTestIncognito {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		ChromeOptions options = new ChromeOptions();
////		options.addArguments("--incognito");
//		options.addArguments("--incognito");
//		options.addArguments("--start-maximized");

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito"); // Enable incognito mode
		options.addArguments("--start-maximized"); // Optional: start maximized

		WebDriver driver = new ChromeDriver(options);
		driver.get("https://demo.nopcommerce.com/");

	}

}
