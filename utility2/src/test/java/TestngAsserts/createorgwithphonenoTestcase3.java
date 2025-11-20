package TestngAsserts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcat.crm.objectrepositoryutility.HomePage;
import com.comcat.crm.objectrepositoryutility.OrganizationPage;
import com.comcat.crm.objectrepositoryutility.Organizationinfo;

import Baseutility.Baseclass;

public class createorgwithphonenoTestcase3 extends Baseclass{
	@Test (groups = {"regressionTest"})
	public void createorgwithindustryTest() throws InterruptedException, EncryptedDocumentException, IOException {
		// Generate random number
		int randomint = jlib.getRandomNumber();

		// read the script dta from excel file
		String orgname = elib.getDataFromExcel("org", 7, 1) + randomint;
		String industry = elib.getDataFromExcel("org", 7, 4);
		// create organization
		Thread.sleep(2000);
		HomePage hp = new HomePage(driver);
		hp.orglink();
		Thread.sleep(2000);

		// create organization with industry
		OrganizationPage orgp = new OrganizationPage(driver);
		orgp.createorgbtn();
		orgp.createorg(orgname, industry);
		orgp.savebutton();
		// varify header msg
		Thread.sleep(2000);
		Organizationinfo info = new Organizationinfo(driver);
		String actHeader = info.headertext();
		boolean status = actHeader.contains(orgname);
		System.out.println(orgname);
		
		Assert.assertEquals(status, true);
	 
		String actualindustry = info.actualindustry();
		boolean industrystatus = actualindustry.equals(industry);
		Assert.assertEquals(industrystatus, true);

	}

}
