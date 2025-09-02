package class45DependsonMethodAndGrouping;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethods {

	
	@Test(priority = 1)
	public void m1() {
		
		Assert.assertTrue(false);
		
	}
	@Test(priority = 2,dependsOnMethods = {"m1"})
	public void m2() {
		Assert.assertTrue(true);
	}
	@Test(priority = 3,dependsOnMethods = {"m2"})
	public void m3() {
		Assert.assertTrue(true);
	}
	@Test(priority = 4)
	public void m4() {
		Assert.assertTrue(true);
	}


	
}
