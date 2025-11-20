package PracticeTestg;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataproviderTest {
	@Test(dataProvider = "getData")
	public void createcontactTest(String firstname, String Lastname)
	{
		System.out.println("FN "+firstname+" LN "+Lastname);
	}
	
	@DataProvider
	public Object[][] getData()
	{
		Object[][] objArr = new Object[3][2];
		objArr[0][0]="rajeev";
		objArr[0][1]="Nandi";
		objArr[1][0]="Mahatma";
		objArr[1][1]="Gandhi";
		objArr[2][0]="Michele";
		objArr[2][1]="jackson";
		return objArr;
	}

}
