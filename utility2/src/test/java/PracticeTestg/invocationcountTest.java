package PracticeTestg;

import org.testng.annotations.Test;

public class invocationcountTest {
	@Test(invocationCount = 5)
	public void createcontact()
	{
		System.out.println("execeute create contact with==>HDFC");
	}
	@Test(invocationCount = 2)
	public void modifycontact()
	{
		System.out.println("execeute modify contact with==>HDFC===>ICICI");
	}
	@Test (enabled = false)
	public void deletecontact()
	{
		System.out.println("execeute delete contact with==>ICICI");
	}
}
