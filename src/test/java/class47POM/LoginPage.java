package class47POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
//	Constructor
	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}
	
	
//	locators
	By text_username_loc = By.name("username");
	By text_password_loc = By.name("password");
	By btn_login_loc = By.xpath("//button[text()=' Login ']");
			

//	Action methods
	
	public void setUserName(String username) {
		driver.findElement(text_username_loc).sendKeys(username);
	}
	
	public void setUserPassword(String password) {
		driver.findElement(text_password_loc).sendKeys(password);
	}
	
	public void clickLogin() {
		driver.findElement(btn_login_loc).click();;
	}

}
