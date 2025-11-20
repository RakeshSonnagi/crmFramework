package Objectrepositoryutlility;

import java.io.IOException;

 import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.webdriverutility.javautility;
import com.comcast.crm.generic.webdriverutility.webDriverutility;
import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;
import com.comcat.crm.objectrepositoryutility.HomePage;
import com.comcat.crm.objectrepositoryutility.LoginPage;
import com.comcat.crm.objectrepositoryutility.OrganizationPage;
import com.comcat.crm.objectrepositoryutility.Organizationinfo;
import com.comcat.crm.objectrepositoryutility.ProjecttaskinfoPage;
import com.comcat.crm.objectrepositoryutility.Qickcreate;

public class createtaskTestcase16 {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		//create object
		   Fileutility flib=new Fileutility();
		    Excelutility elib = new Excelutility();
		    javautility jlib = new javautility();
		    webDriverutility wlib = new webDriverutility();	
			String BROWSER = flib.getDataFromPropertiesFile("browser");
			String URL = flib.getDataFromPropertiesFile("url");
			String USERNAME = flib.getDataFromPropertiesFile("username");
			String PASSWORD = flib.getDataFromPropertiesFile("password");
			//Generate random number
			 int randomint = jlib.getRandomNumber();
			 String startdate = jlib.getSystemDateYYYYMMDD();
			 String enddate = jlib.getRequiredDateYYYYMMDD(30);
			//read the script dta from excel file
			String projectname = elib.getDataFromExcel("project",1,1)+randomint;
			String taskname = elib.getDataFromExcel("project",1,2)+randomint;
			String orgname=elib.getDataFromExcel("project",1,3)+randomint;
			
		
			WebDriver driver=null;

			if(BROWSER.equals("firefox"))
			{
				driver=new FirefoxDriver();
				
			}
			else if(BROWSER.equals("chrome"))
			{
				driver=new ChromeDriver();
			}
			
			 //login to application
			driver.get(URL);
			driver.manage().window().maximize();
			//implicit wait from webdriver
			wlib.waitForPageLoad(driver);
			LoginPage  lp=new LoginPage(driver);
			lp.getloginToapp(USERNAME, PASSWORD);
			System.out.println("Logged in successfully");
			
			
			HomePage hp=  new HomePage(driver);
			hp.organizationlink();
			OrganizationPage op = new OrganizationPage(driver);
			op.createorganization();
			op.organizationame(orgname);
			op.savebutton();
			 
			Organizationinfo info = new Organizationinfo(driver);
			String text1 = info.headertext();
			String text2=info.actualorgtext();
			if(text1.contains(text2))
			{
				System.out.println("Organization created succesfully with phone number");
			}
			else
			{
				System.out.println("Organization created succesfully with phone number");
			}
            op.Quickcreate();	
            op.QuickcreateDD();
            Qickcreate qc= new Qickcreate(driver);
            qc.projectnames(projectname);
            qc.StartDate(startdate);
            qc.EndDate(enddate);
            qc.SaveButton();
            qc.QuickcreateTask();
            qc.ProjectTaskName(taskname);
            qc.RelatedTo();
            wlib.switchToTabonURL(driver,"module=Project&action");
            qc.SearchTextField(projectname);
            qc.SearchButton();
            qc.link();
            wlib.switchToTabonURL(driver,"DetailView&module");
            qc.SaveButton();
            ProjecttaskinfoPage taskinfo=new ProjecttaskinfoPage(driver);
            if(taskinfo.Header().contains(taskname))
            {
            	System.out.println("task is created succesfully");
            }
            else {
            	System.out.println("task is  not created");
            }
            hp.logout();
            driver.quit();
           
	}

}
