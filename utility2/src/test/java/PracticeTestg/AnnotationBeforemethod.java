package PracticeTestg;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class AnnotationBeforemethod {
	
	@Test
	public void creatrcontact()
	{
		System.out.println("Execute contact");
	}
	@BeforeMethod
	public void confbm()
	{
		System.out.println("ExecutrBm");
	}
	@Test
	public void ccd()
	{
		System.out.println("execute ccd");
	}
	@AfterMethod
	public void Am()
	{
		System.out.println("execute Am");
	}
	@BeforeClass
	public void Bc()
	{
		System.out.println("execute Bc");
	}
	@AfterClass
	public void Ac()
	{
		System.out.println("execute Ac");
	}
	@BeforeSuite
	public void Bs()
	{
		System.out.println("execute Bs");
	}
	@AfterSuite
	public void As()
	{
		System.out.println("execute As");
	}
	

}
