package class47POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPagePageFactory {

WebDriver driver;
	
//	Constructor
	public LoginPagePageFactory(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
//	locators
//	@FindBy(name = "username") WebElement text_username_ele;
	@FindBy(how=How.NAME, using = "username") WebElement text_username_ele;
	@FindBy(name = "password") WebElement text_Password_ele;
	@FindBy(xpath = "//button[text()=' Login ']") WebElement btn_login_ele;


			

//	Action methods
	
	public void setUserName(String username) {
		text_username_ele.sendKeys(username);
	}
	
	public void setUserPassword(String password) {
		text_Password_ele.sendKeys(password);
	}
	
	public void clickLogin() {
		btn_login_ele.click();
	}
	
}
