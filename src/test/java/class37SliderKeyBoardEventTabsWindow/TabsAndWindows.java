package class37SliderKeyBoardEventTabsWindow;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsAndWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/");
		
//		driver.switchTo().newWindow(WindowType.TAB); // open new and witch to new Tab
		driver.switchTo().newWindow(WindowType.WINDOW); // open new and witch to new window

		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");

		
	}

}
