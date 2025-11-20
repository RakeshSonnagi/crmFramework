package PracticeTestg;

import org.testng.annotations.Test;

public class dependsonTest2 {

	@Test
	public void createcontact()
	{
		System.out.println("execeute create contact with==>HDFC");
	}
	@Test(dependsOnMethods = "createcontact")
	public void modifycontact()
	{
		System.out.println("execeute modify contact with==>HDFC===>ICICI");
	}
	@Test(dependsOnMethods = "modifycontact")
	public void deletecontact()
	{
		System.out.println("execeute delete contact with==>ICICI");
	}
}
