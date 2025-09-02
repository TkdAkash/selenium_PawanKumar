package calss31AlertsandFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HanfleFrames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://ui.vision/demo/webtest/frames/");
		
//		frame2
		WebElement frame2 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(frame2);
		driver.findElement(By.name("mytext2")).sendKeys("Akash");
		
		driver.switchTo().defaultContent();
		
//		frame 4
//		WebElement frame4 = driver.findElement(By.xpath("//frame[@src='frame_4.html']"));
//		driver.switchTo().frame(frame4);
//		driver.findElement(By.name("mytext4")).sendKeys("Sharma");
		
//		frame 3
		WebElement frame3 = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(frame3);
		driver.findElement(By.name("mytext3")).sendKeys("Sharma");
		
		driver.switchTo().frame(0);
		
		driver.findElement(By.id("i6")).click();
		
	}

}
