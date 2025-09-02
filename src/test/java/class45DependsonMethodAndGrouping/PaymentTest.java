package class45DependsonMethodAndGrouping;

import org.testng.annotations.Test;

public class PaymentTest {

	@Test(priority = 4, groups = {"Sanity","Regression","Functional"})
	public void testPaymentInRupees() {
		System.out.println("testPaymentInRupees");
	}
	
	@Test(priority = 5, groups = {"Sanity","Regression","Functional"})
	public void testPaymentInDollar() {
		System.out.println("testPaymentInDollar");
	}
}
