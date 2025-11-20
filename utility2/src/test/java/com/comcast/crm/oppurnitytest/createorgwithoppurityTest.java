package com.comcast.crm.oppurnitytest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.generic.webdriverutility.utilityclassobject;
import com.comcast.crm.listnerutility.ListnerImp;
import com.comcat.crm.objectrepositoryutility.DocumentsPage;
import com.comcat.crm.objectrepositoryutility.HomePage;
import com.comcat.crm.objectrepositoryutility.OrganizationPage;
import com.comcat.crm.objectrepositoryutility.Organizationinfo;
import com.comcat.crm.objectrepositoryutility.ProjecttaskinfoPage;
import com.comcat.crm.objectrepositoryutility.Qickcreate;
import com.comcat.crm.objectrepositoryutility.opportunitiesPage;

import Baseutility.Baseclass;
@Listeners(com.comcast.crm.listnerutility.ListnerImp.class)

public class createorgwithoppurityTest extends Baseclass {

	@Test(/*groups = "regressionTest"*/)
	public void createorgoppurnity() throws EncryptedDocumentException, IOException, InterruptedException {
		// Generate random number
		int randomint = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO," read the data from excel");
		String orgname = elib.getDataFromExcel("contact", 3, 3) + randomint;
		String industry = elib.getDataFromExcel("contact", 3, 4);
		String type = elib.getDataFromExcel("contact", 3, 5);
		String phone = elib.getDataFromExcel("contact", 3, 6);
		// oppurnity name
		String oppurnityname = elib.getDataFromExcel("product", 2, 3) + randomint;
		HomePage hp = new HomePage(driver);
		hp.getOrglink().click();
		utilityclassobject.gettest().log(Status.INFO," navigate to organization page");
		OrganizationPage op = new OrganizationPage(driver);
		op.createorgbtn();
		op.createorg(orgname, industry);
		op.createorgwithphone(type);
		op.enterphoneno(phone);
 		op.savebutton();
 		utilityclassobject.gettest().log(Status.INFO," organization created with industry, type, phone successfully");
		Thread.sleep(2000);
		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2 = info.actualorgtext();
		Assert.assertTrue(text1.contains(text2));
		utilityclassobject.gettest().log(Status.PASS,text2+" Organization created succesfully with phone number");
		op.getOpportunitieslink().click();
		ListnerImp.test.log(Status.INFO,text2+" navigate to oppurnity link");
		opportunitiesPage oppu = new opportunitiesPage(driver);
		oppu.getCreateoppurnityimg().click();
		oppu.oppurnityname(oppurnityname);
		oppu.relatedtoorganization();
		Thread.sleep(2000);
		utilityclassobject.gettest().log(Status.INFO,"Add organization name");
		wlib.switchToTabonURL(driver, "vtlibPopupView&forfield");
		oppu.searchorg(orgname);
		oppu.searchbutton();
		Thread.sleep(2000);
		oppu.linkon();
		wlib.switchToTabonURL(driver, "Potentials&action");
		Thread.sleep(2000);
		oppu.saveButton();
		utilityclassobject.gettest().log(Status.INFO,"oppurnity created with organization succcessfully");
		Thread.sleep(2000);
		Assert.assertTrue(oppu.actualheder().contains(oppurnityname));
		utilityclassobject.gettest().log(Status.PASS,oppurnityname+"  oppurnity name verified successfully");		 
	}

	@Test(/*groups = "regressionTest"*/)
	public void createorgprojecttask() throws EncryptedDocumentException, IOException, InterruptedException {
		// Generate random number
		int randomint = jlib.getRandomNumber();
		String startdate = jlib.getSystemDateYYYYMMDD();
		String enddate = jlib.getRequiredDateYYYYMMDD(30);
		// read the script dta from excel file
		utilityclassobject.gettest().log(Status.INFO," read the data from excel");
		String projectname = elib.getDataFromExcel("project", 1, 1) + randomint;
		String taskname = elib.getDataFromExcel("project", 1, 2) + randomint;
		String orgname = elib.getDataFromExcel("project", 1, 3) + randomint;
		HomePage hp = new HomePage(driver);
		hp.organizationlink();
		utilityclassobject.gettest().log(Status.INFO," navigate to organization page");
		OrganizationPage op = new OrganizationPage(driver);
		op.createorganization();
		op.organizationame(orgname);
		op.savebutton();
		utilityclassobject.gettest().log(Status.INFO," organization created successfully");
		Thread.sleep(2000);
		Organizationinfo info = new Organizationinfo(driver);
		String text1 = info.headertext();
		String text2 = info.actualorgtext();
		Assert.assertTrue(text1.contains(text2));
		utilityclassobject.gettest().log(Status.PASS,"Organization created succesfully with phone number");
		utilityclassobject.gettest().log(Status.INFO," navigate to quick create");
		op.Quickcreate();
		op.QuickcreateDD();
		Thread.sleep(2000);
		Qickcreate qc = new Qickcreate(driver);
		qc.projectnames(projectname);
		qc.StartDate(startdate);
		qc.EndDate(enddate);
		qc.SaveButton();
		utilityclassobject.gettest().log(Status.INFO,"project is created successfully");
		Thread.sleep(2000);
		utilityclassobject.gettest().log(Status.INFO,"navigate to quick create task");
		qc.QuickcreateTask();
		Thread.sleep(2000);
		qc.ProjectTaskName(taskname);
		qc.RelatedTo();
		wlib.switchToTabonURL(driver, "module=Project&action");
		qc.SearchTextField(projectname);
		qc.SearchButton();
		Thread.sleep(2000);
		qc.link();
		wlib.switchToTabonURL(driver, "DetailView&module");
		qc.SaveButton();
		utilityclassobject.gettest().log(Status.INFO,"navigated to project name and selected project name");
		Thread.sleep(2000);
		ProjecttaskinfoPage taskinfo = new ProjecttaskinfoPage(driver);
		Assert.assertTrue(taskinfo.Header().contains(taskname));
		utilityclassobject.gettest().log(Status.PASS,"task is created succesfully with organization and project"); 
	}

	@Test(/*groups = "smokeTest"*/)
	public void createdocument() throws IOException, InterruptedException {
		// Generate random number
		int randomint = jlib.getRandomNumber();
		// read the script dta from excel file
		utilityclassobject.gettest().log(Status.INFO,"read data from excel");
		String title = elib.getDataFromExcel("Title", 1, 1) + randomint;
		HomePage hp = new HomePage(driver);
		hp.documentlink();
		utilityclassobject.gettest().log(Status.INFO,"navigate to document page");
		DocumentsPage docp = new DocumentsPage(driver);
		docp.cretedocument();
		docp.getTitle().sendKeys(title);
		wlib.scrollToelement(driver, docp.getFilename());
		docp.getFilename().sendKeys("D:/p1/read.xlsx");
		docp.savebutton();
		utilityclassobject.gettest().log(Status.INFO," File added successfully");
		Thread.sleep(2000);
		Assert.assertTrue(docp.actualheader().contains(title));
		utilityclassobject.gettest().log(Status.PASS,"Docuent is created and verified ");
		
	}
}
