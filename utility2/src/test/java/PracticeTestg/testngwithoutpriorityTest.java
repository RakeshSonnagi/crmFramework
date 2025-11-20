package PracticeTestg;

import org.testng.annotations.Test;

public class testngwithoutpriorityTest {
//make ever tc independant
	@Test
	public void createcontact()//------1
	{
		System.out.println("create contact");
	}
	@Test
	public void modifycontact()//-------3
	{
		System.out.println("crete contact");
		System.out.println("modify contact");
		
		
	}
	@Test
	public void deletecontact()//--------2
	{
		System.out.println("create contact");
		System.out.println("modify contact");
		System.out.println("delete contact");
	}
}
