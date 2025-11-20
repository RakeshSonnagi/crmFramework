package PracticeTestg;

import org.testng.annotations.Test;

public class tesgpriorityTest {
	@Test(priority = 1)
	public void createcontact()
	{
		System.out.println("execute contact");
	}
	@Test(priority=2)
	public void modifycontact()
	{
		System.out.println("execute modify contact");
	}
	@Test(priority=3)
	public void deletecontact()
	{
		System.out.println("execute delete contact");
	}

}
