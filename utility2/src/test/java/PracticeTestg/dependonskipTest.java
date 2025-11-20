package PracticeTestg;

import org.testng.annotations.Test;

public class dependonskipTest {

	@Test
	public void createcontact()
	{
		System.out.println("Execute create order TEst==>123");
		String str=null;
		System.out.println(str.equals("123"));
	}
	@Test(dependsOnMethods = "createcontact")
	public void billingadress()
	{
		System.out.println("execute billing adress==>123");
	}
}
