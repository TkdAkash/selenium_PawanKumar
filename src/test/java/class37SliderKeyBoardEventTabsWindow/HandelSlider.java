package class37SliderKeyBoardEventTabsWindow;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandelSlider {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		driver.manage().window().maximize();

		Actions act = new Actions(driver);
		
		/* move slider to right
		WebElement min_length = driver.findElement(By.xpath("//div[@id='slider-range']/span[1]"));
		System.out.println(min_length.getLocation());
//		System.out.println(min_length.getLocation().getX());
//		System.out.println(min_length.getLocation().getY());
	
		act.dragAndDropBy(min_length, 100, 0).perform();
		System.out.println(min_length.getLocation());
		
		*/
		
		//
//		move slider to right
		WebElement max_length = driver.findElement(By.xpath("//div[@id='slider-range']/span[2]"));
		System.out.println(max_length.getLocation());
		Thread.sleep(5000);
		act.dragAndDropBy(max_length, -60, 0).perform();
		System.out.println(max_length.getLocation());

		
	}

}
