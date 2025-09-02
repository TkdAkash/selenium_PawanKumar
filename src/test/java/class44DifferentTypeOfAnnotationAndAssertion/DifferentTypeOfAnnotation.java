package class44DifferentTypeOfAnnotationAndAssertion;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DifferentTypeOfAnnotation {

	@BeforeMethod
	void login() {
		System.out.println("Login");
	}
	
	@Test(priority = 1)
	void search() {
		System.out.println("Serach");
	}
	
	@Test(priority = 2)
	void advanceSearch() {
		System.out.println("Advance search");
		
	}
	
	@AfterMethod
	void logout() {
		System.out.println("Logout");
	}
	
	
}
