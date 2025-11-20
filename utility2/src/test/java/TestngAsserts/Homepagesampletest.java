package TestngAsserts;

import java.lang.reflect.Method;

import org.openqa.selenium.support.events.EventFiringDecorator;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Homepagesampletest {


	@Test 
	public void homePageTest(Method mtd)
	{
	Reporter.log(mtd.getName()+"Test start",true);
		SoftAssert assertobj = new SoftAssert();
		Reporter.log("Step-1",true);
		Reporter.log("Step-2",true);
		Assert.assertEquals("Home", "Home");
		Reporter.log("Step-3",true);
		assertobj.assertEquals("Home", "Home");
		Reporter.log("Step-4",true);
		assertobj.assertAll();
		Reporter.log(mtd.getName()+"Test end",true);
	}
	@Test 
	public void homePagesampleTest(Method mtd)
	{
		Reporter.log(mtd.getName()+"Test start");
		SoftAssert assertobj = new SoftAssert();
		Reporter.log("Step-1",true);
		Reporter.log("Step-2",true);
		//assertobj.assertTrue(true);
		Reporter.log("Step-3",true);
		Reporter.log("Step-4",true);
		assertobj.assertAll();
		System.out.println(mtd.getName()+"Test end");
    
	}

}
