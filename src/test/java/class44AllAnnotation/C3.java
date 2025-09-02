package class44AllAnnotation;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class C3 {

	@Test
	void serachC3() {
		System.out.println("serachC3");
	}

	@BeforeSuite
	void beforeSuit() {
		System.out.println("beforeSuitC3");
	}
	
	@AfterSuite
	void afterSuit() {
		System.out.println("afterSuitC3");
	}
	
}

