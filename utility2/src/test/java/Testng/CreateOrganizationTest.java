package Testng;

 
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.xmlbeans.impl.xb.xsdschema.impl.ListDocumentImpl.ListImpl;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.comcast.crm.listnerutility.ListnerImp;
import com.comcat.crm.objectrepositoryutility.HomePage;
import com.comcat.crm.objectrepositoryutility.OrganizationPage;
import com.comcat.crm.objectrepositoryutility.Organizationinfo;

import Baseutility.Baseclass;

@Listeners(com.comcast.crm.listnerutility.ListnerImp.class)

public class CreateOrganizationTest extends Baseclass {

	@Test (groups = {"smokeTest"})
	public void createorgTest() throws EncryptedDocumentException, IOException, InterruptedException {

		// read the script dta from excel file
		ListnerImp.test.log(Status.INFO,"read data from Excel");
		String orgname = elib.getDataFromExcel("org", 7, 1) + jlib.getRandomNumber();
		String industry = elib.getDataFromExcel("org", 7, 4);
		// create organization
		Thread.sleep(2000);
		HomePage hp = new HomePage(driver);
		hp.orglink();
		Thread.sleep(2000);
		// create organization with industry
		OrganizationPage orgp = new OrganizationPage(driver);
		orgp.createorgbtn();
		ListnerImp.test.log(Status.INFO,"navigate to create organization page");
		orgp.createorg(orgname, industry);
		orgp.savebutton();
		// varify header msg
		Thread.sleep(2000);
		Organizationinfo info = new Organizationinfo(driver);
		Assert.assertTrue(info.headertext().contains(orgname));
		ListnerImp.test.log(Status.INFO,orgname+" organization name is verified ");

		//Reporter.log(orgname+" organization name is verified ",true);
		 

	}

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
		        Assert.assertTrue(info.headertext().contains(orgname));
		        Reporter.log(orgname+" organization anme is verified successfully ",true);
		        Assert.assertTrue(info.actualindustry().equals(industry));
		        Reporter.log(industry+" Industry verified successfully ",true);
		 
	}

	@Test (groups = {"regressionTest"})
	
	public void createorgwithphonenoTest() throws EncryptedDocumentException, IOException, InterruptedException {
		// Generate random number
		int randomint = jlib.getRandomNumber();

		// read the script dta from excel file
		String orgname = elib.getDataFromExcel("org", 7, 2) + randomint;
		String industry = elib.getDataFromExcel("org", 7, 4);
		String type = elib.getDataFromExcel("org", 7, 5);
		String phone = elib.getDataFromExcel("org", 7, 6);

		HomePage hp = new HomePage(driver);
		hp.getOrglink().click();
		OrganizationPage op = new OrganizationPage(driver);
		op.createorgbtn();
		op.createorg(orgname, industry);
		op.createorgwithphone(type);
		op.enterphoneno(phone);
		System.out.println("phone number succesfully added");
		op.savebutton();

		Thread.sleep(3000);
		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2 = info.actualorgtext();
		boolean actheader2=text1.contains(text2);
		Assert.assertEquals(actheader2, true);
		//Assert.assertTrue(text1.contains(orgname));
		Reporter.log(orgname+" organization name is created ",true);
		 
		String actindustryname = info.actualindustry();
		boolean actindname = actindustryname.contains(industry);
		SoftAssert assertobj= new SoftAssert();
		assertobj.assertEquals(actindname, true);
		 Reporter.log(industry+" industru verified "+true);
		 
		  boolean acttype = info.actualtype().equals(type);
		  assertobj.assertEquals(acttype, true);
		  Reporter.log(type+" type is verified ",true);
		  
		 
			boolean actphone = info.actualphoneno().equals(phone);
			  assertobj.assertEquals(actphone, true);
			  Reporter.log(phone+" phone is verified ",true);
				assertobj.assertAll();
 
		}
	}


