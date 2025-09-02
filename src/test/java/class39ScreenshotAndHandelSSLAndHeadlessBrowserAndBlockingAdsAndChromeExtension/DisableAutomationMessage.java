package class39ScreenshotAndHandelSSLAndHeadlessBrowserAndBlockingAdsAndChromeExtension;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableAutomationMessage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		ChromeOptions options = new ChromeOptions();
////		option.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
//		options.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });
//
//		options.setExperimentalOption("useAutomationExtension", false);
//		options.addArguments("--disable-blink-features=AutomationControlled");

		ChromeOptions options = new ChromeOptions();
//		options.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });
//		options.setExperimentalOption("useAutomationExtension", false);
//		options.addArguments("--disable-blink-features=AutomationControlled");

		options.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });
		options.setExperimentalOption("useAutomationExtension", false);

		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();

		driver.get("https://demo.nopcommerce.com/");
	}

}
