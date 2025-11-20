package com.crm.generic.baseutility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
 
public class Baseclass {
	
	 
	@BeforeMethod(groups = {"smokeTest","regressionTest"})
	public void confbm()
	{
		System.out.println("ExecutrBm");
	}
	 
	@AfterMethod(groups = {"smokeTest","regressionTest"})
	public void Am()
	{
		System.out.println("execute Am");
	}
	@BeforeClass(groups = {"smokeTest","regressionTest"})
	public void Bc()
	{
		System.out.println("execute Bc");
	}
	@AfterClass(groups = {"smokeTest","regressionTest"})
	public void Ac()
	{
		System.out.println("execute Ac");
	}
	@BeforeSuite(groups = {"smokeTest","regressionTest"})
	public void Bs()
	{
		System.out.println("execute Bs");
	}
	@AfterSuite(groups = {"smokeTest","regressionTest"})
	public void As()
	{
		System.out.println("execute As");
	}
	@BeforeTest(groups = {"smokeTest","regressionTest"})
	public void Bt()
	{
		System.out.println("execute Bt");
	}
	@AfterTest(groups = {"smokeTest","regressionTest"})
	public void At()
	{
		System.out.println("execute At");
	}
}
