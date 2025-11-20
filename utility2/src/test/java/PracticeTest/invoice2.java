package PracticeTest;

import org.jspecify.annotations.Nullable;
import org.testng.Assert;
import org.testng.annotations.Test;

import Baseutility.Baseclass;

public class invoice2 extends Baseclass {

	@Test
	public void createinvoicetest2()
	{
		System.out.println("execute create invoice test");
		@Nullable
		String acttitle = driver.getTitle();
	    boolean status = acttitle.contains("Home11");
		Assert.assertEquals(true, status);
		System.out.println("Step-1");
	}
	@Test
	public void createinvoicewithcontactTest()
	{
		System.out.println("execyte create invoice with contact Test");
		System.out.println("Step-1");
		System.out.println("Step-2");
		System.out.println("Step-3");

		
	}
}
