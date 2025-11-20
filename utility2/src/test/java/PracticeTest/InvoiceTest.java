package PracticeTest;

import org.jspecify.annotations.Nullable;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Baseutility.Baseclass;
@Listeners(com.comcast.crm.listnerutility.ListnerImp.class)
public class InvoiceTest extends Baseclass{

	@Test
	public void createinvoicetest()
	{
		System.out.println("execute create invoice test");
		@Nullable
		String acttitle = driver.getTitle();
	 boolean status = acttitle.contains("Home3");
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
