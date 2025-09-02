package class44AllAnnotation;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class C1 {

	@Test
	void searchC1() {
		System.out.println("searchC1");
	}
	
	@BeforeMethod
	void beforeMethod() {
		System.out.println("beforeMethod");
	}
	
	@BeforeClass
	void beforeClass() {        
		System.out.println("beforeClass");
	}
	
	@AfterTest
	void afterTest() {
		System.out.println("afterTest");
	}
	
}
