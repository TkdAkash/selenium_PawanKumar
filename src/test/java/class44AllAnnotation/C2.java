package class44AllAnnotation;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C2 {
	
	@Test
	void searchC2() {
		System.out.println("searchC2");
	}
	
	@AfterMethod
	void afterMethod() {
		System.out.println("afterMethodC2");
	}
	
	@AfterClass
	void beforeClass() {
		System.out.println("afterclassC2");
	}
	
	@BeforeTest
	void beforeTest() {
		System.out.println("beforeTestC2");
	}

}
