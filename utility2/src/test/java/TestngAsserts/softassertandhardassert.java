package TestngAsserts;

import java.lang.reflect.Method;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class softassertandhardassert {

	@Test 
	public void homePageTest(Method mtd)
	{
		System.out.println(mtd.getName()+"Test start");
		SoftAssert assertobj = new SoftAssert();
		System.out.println("Step-1");
		System.out.println("Step-2");
		Assert.assertEquals("Home", "HomePage");
		System.out.println("Step-3");
		assertobj.assertEquals("Home-crm", "Home");
		System.out.println("Step-4");
		assertobj.assertAll();
		System.out.println(mtd.getName()+"Test end");
	}
	@Test 
	public void homePagesampleTest(Method mtd)
	{
		System.out.println(mtd.getName()+"Test start");
		SoftAssert assertobj = new SoftAssert();
		System.out.println("Step-1");
		System.out.println("Step-2");
		assertobj.assertTrue(true);
		System.out.println("Step-3");
 		System.out.println("Step-4");
		assertobj.assertAll();
		System.out.println(mtd.getName()+"Test end");
	}
}
