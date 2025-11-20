package Baseutility;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class Baseclasse342 {

	@BeforeSuite
	public void Bs()
	{
		
		System.out.println("before suite");
	}
	@BeforeClass
	public void Bc()
	{
		
		System.out.println("before class");
	}
	@BeforeMethod
	public void Bm()
	{
		
		System.out.println("before method");
	}
	@AfterMethod
	public void am()
	{
		
		System.out.println("after method");
	}
	@AfterSuite
	public void As()
	{
		
		System.out.println("after suite");
	}
	 
	 
	
}
