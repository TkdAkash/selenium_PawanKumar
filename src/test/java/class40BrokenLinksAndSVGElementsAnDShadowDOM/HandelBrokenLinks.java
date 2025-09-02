package class40BrokenLinksAndSVGElementsAnDShadowDOM;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandelBrokenLinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();

		List<WebElement> totalNoOfLinks = driver.findElements(By.tagName("a"));
		System.out.println("Total no of links"+totalNoOfLinks.size());
		
		int brokenLink = 0;
		int nonBrokenLink =0;
		
		for(WebElement linkElements:totalNoOfLinks) {
			
			String hrefValue = linkElements.getAttribute("href");
			
			if(hrefValue == null || hrefValue.isEmpty()){
				System.out.println("Does not contain link");
				continue;
			}
			
//			Hit Url to server
			try {
					
				URL urlLink = new URL(hrefValue); //convert string url to URL type
				HttpURLConnection conn = (HttpURLConnection) urlLink.openConnection(); //open connection to server
				conn.connect(); //connect to server and sent request
				
				if(conn.getResponseCode()>= 400) {
					System.out.println(hrefValue+"====> is broken link ");
					brokenLink++;
				}
				else {
					System.out.println(hrefValue+"=====> is not a broken link");
					nonBrokenLink++;
				}
			} catch (Exception e) {
					// TODO: handle exception
			}
		}
		
		System.out.println("BrokenLink: "+brokenLink);
		System.out.println("Non BrokenLink: "+nonBrokenLink);

		
		
	}

}
