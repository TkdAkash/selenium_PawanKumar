package class47TestListenerAndExtentReport;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListner implements ITestListener {

	public void onStart(ITestContext context) {
		System.out.println(" Test Execution is initated..... ");
		
		
	}

	public void onTestStart(ITestResult result) {
		System.out.println(" Method started..... ");

	}

	public void onTestSuccess(ITestResult result) {
		System.out.println(" Test Method passed..... ");
	}

	public void onTestFailure(ITestResult result) {
		System.out.println(" Test Method Failed..... ");
	}


	public void onTestSkipped(ITestResult result) {
		System.out.println(" Test Method Skipped..... ");
	}

	public void onFinish(ITestContext context) {
		System.out.println(" Test Finished..... ");
	}

}
