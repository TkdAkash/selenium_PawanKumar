package class43TestNG;

import org.testng.annotations.Test;

public class testNGConcept {
	
	@Test(priority = 1)
	void login() {
		System.out.println("log");
	}
	
	@Test
	void logout() {
		System.out.println("log");
	}

}
