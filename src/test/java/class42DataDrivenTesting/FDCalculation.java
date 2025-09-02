package class42DataDrivenTesting;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FDCalculation {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
		driver.manage().window().maximize();
		
		WebElement calDiv = driver.findElement(By.cssSelector(".cal_div"));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView()", calDiv);
		
		
		String filePath = System.getProperty("user.dir")+"\\testData\\caldata.xlsx";
		
		int row = ExcelUtils.getRowCount(filePath, "Sheet1");
		int cell = ExcelUtils.getCellCount(filePath, "Sheet1", 1);
		
		for(int r=1; r<=row; r++) {
			
			String principle = ExcelUtils.getCellData(filePath, "Sheet1", r, 0);
			String rateofinterest=ExcelUtils.getCellData(filePath, "Sheet1",r,1);
			String per1=ExcelUtils.getCellData(filePath, "Sheet1",r,2);
			String per2=ExcelUtils.getCellData(filePath, "Sheet1",r,3);
			String fre=ExcelUtils.getCellData(filePath, "Sheet1",r,4);
			String exp_mvalue=ExcelUtils.getCellData(filePath, "Sheet1",r,5);
			
//			Pass value to application
			driver.findElement(By.name("principal")).sendKeys(principle);
			driver.findElement(By.name("interest")).sendKeys(rateofinterest);
			driver.findElement(By.name("tenure")).sendKeys(per1);
			
			Select yrDrp = new Select(driver.findElement(By.name("tenurePeriod")));
			yrDrp.selectByVisibleText(per2);
			
			Select freqDrp = new Select(driver.findElement(By.name("frequency")));
			freqDrp.selectByVisibleText(fre);
		
			driver.findElement(By.xpath("//div[@class='CTR PT15']/a[1]/img")).click();
		
			String actualValue = driver.findElement(By.xpath("//span[@id='resp_matval']/strong")).getText();
			
			if(Double.parseDouble(exp_mvalue) == Double.parseDouble(actualValue)) {
				
				System.out.println("Passed");
				ExcelUtils.setCellValue(filePath, "Sheet1", r, 7, "Passed");
				ExcelUtils.fillGreenColor(filePath, "Sheet1", r, 7);

			}
			else {
				System.out.println("Failed"+" --> Expected: "+exp_mvalue+" Actual value: "+actualValue);
				ExcelUtils.setCellValue(filePath, "Sheet1", r, 7, "Failed");
				ExcelUtils.fillRedColor(filePath, "Sheet1", r, 7);
			}
			
			driver.findElement(By.xpath("//div[@class='CTR PT15']/a[2]/img")).click();
		}
		

	}

}