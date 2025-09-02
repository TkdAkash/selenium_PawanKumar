package class44DifferentTypeOfAnnotationAndAssertion;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionConcept {

//	@Test
	public void Hard_Assertion() {
		
		Assert.assertEquals(1, 1);
		Assert.assertNotEquals(1, 2);
		Assert.assertTrue(true);
		Assert.assertTrue(false);
		Assert.assertFalse(false);
		Assert.assertFalse(true);
		Assert.fail();
	
	}
	
	@Test
	public void Soft_Assertion() {
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(1, 1);
		sa.assertAll();
	}
	
	
}
