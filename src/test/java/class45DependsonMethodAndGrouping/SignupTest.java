package class45DependsonMethodAndGrouping;

import org.testng.annotations.Test;

public class SignupTest {
	
	@Test(priority = 1, groups = {"Regression"})
	public void testSignupByEmail() {
		System.out.println("testSignupByEmail");
	}
	
	@Test(priority = 2, groups = {"Regression"})
	public void testSignupByFacebook() {
		System.out.println("testSignupByFacebook");
	}
	
	@Test(priority = 3, groups = {"Regression"})
	public void testSignupBySSO() {
		System.out.println("testSignupBySSO");
	}

}
