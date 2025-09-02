package class45DependsonMethodAndGrouping;

import org.testng.annotations.Test;

public class LoginTest {

	@Test(priority = 1,groups = {"Sanity"})
	public void testLoginByEmail() {
		System.out.println("TestLoginByEmail");
	}
	
	@Test(priority = 2, groups = {"Sanity"})
	public void testLoginByFacebook() {
		System.out.println("testLoginByFacebook");
	}
	
	@Test(priority = 3, groups = {"Sanity"})
	public void testLoginBySSO() {
		System.out.println("testLoginBySSO");
	}
}
