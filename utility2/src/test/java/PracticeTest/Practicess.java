package PracticeTest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Baseutility.Baseclasse342;
@Listeners(listner.Implementations.class)
public class Practicess  extends Baseclasse342{
@Test
public void abcd()
{
	System.out.println("execute listener==1");
}
	@Test
	public void xyz()
	{
		System.out.println("execute listener==2");

	}

}
