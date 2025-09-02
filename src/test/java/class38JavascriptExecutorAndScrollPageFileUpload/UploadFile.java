package class38JavascriptExecutorAndScrollPageFileUpload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
//		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");

		
//		upload single file
//		driver.findElement(By.id("filesToUpload")).sendKeys("C:\\Users\\2317322\\OneDrive - Cognizant\\Documents\\studymaterial\\Day-30.txt");
	
		
//		uploafd miltiple file
		
		String file1 = "C:\\Users\\2317322\\OneDrive - Cognizant\\Documents\\studymaterial\\Day-30.txt";
		String file2 = "C:\\Users\\2317322\\OneDrive - Cognizant\\Documents\\studymaterial\\Day-28.txt";
		
		driver.findElement(By.id("filesToUpload")).sendKeys(file1+"\n"+file2);

	}

}
