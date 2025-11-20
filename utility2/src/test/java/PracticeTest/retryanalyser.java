package PracticeTest;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(com.comcast.crm.listnerutility.ListnerImp.class)
public class retryanalyser extends Baseutility.Baseclass {

	@Test(retryAnalyzer =com.comcast.crm.listnerutility.retrylistnerImp.class)
	public void activatesim()
	{System.out.println("Execute create invoice test");
	
	Assert.assertEquals(" ", "Login");
	System.out.println("step1");
	
	
	}
}
