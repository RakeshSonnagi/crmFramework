package PracticeTestg;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class datProviderwith3parameterTest {

	@Test(dataProvider = "getData")
	public void createcontact(String Firstname,String Lastname,long Mobileno )
	
	{
		System.out.println("FN "+Firstname+" LN "+Lastname+" Mob "+Mobileno);
	}
	
	@DataProvider
	public Object[][] getData()
	{
		 Object[][] objArr = new Object[3][3];
		 objArr[0][0]="Raj";
		 objArr[0][1]="nandi";
		 objArr[0][2]=9876543219l;
		 
		 objArr[1][0]="Bahu";
		 objArr[1][1]="Bali";
		 objArr[1][2]=9876543218l;
		 
		 objArr[2][0]="Amrendra";
		 objArr[2][1]="jaj";
		 objArr[2][2]=9876543217l;
		 return objArr;
		 
	}
}
