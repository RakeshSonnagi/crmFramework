package webDriverutilityTestcases;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.comcast.crm.generic.webdriverutility.javautility;
import com.comcast.crm.generic.webdriverutility.webDriverutility;
import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;

public class createtasktestcase16 {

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
			driver.findElement(By.name("user_name")).sendKeys(USERNAME);
			driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
			driver.findElement(By.id("submitButton")).click();
			WebElement s3 = driver.findElement(By.xpath("//select[@onchange=\"QCreate(this);\"]"));
			s3.click();
			Thread.sleep(2000);
			wlib.selectByIndex(s3,14);
			driver.findElement(By.name("projectname")).sendKeys(projectname);
			driver.findElement(By.name("startdate")).clear();
			driver.findElement(By.name("startdate")).sendKeys(startdate);
			driver.findElement(By.name("targetenddate")).clear();
			driver.findElement(By.name("targetenddate")).sendKeys(enddate);
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			WebElement s4 = driver.findElement(By.xpath("//select[@onchange=\"QCreate(this);\"]"));
			s4.click();
			Thread.sleep(2000);
			wlib.selectByIndex(s4,16);
			driver.findElement(By.name("projecttaskname")).sendKeys(taskname);
			driver.findElement(By.xpath("//img[@src=\"themes/softed/images/select.gif\"]")).click();
			wlib.switchToTabonURL(driver,"module=Project&action");
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@name=\"search_text\"]")).sendKeys(projectname);
			Thread.sleep(3000);

			driver.findElement(By.xpath("//input[@name=\"search\"]")).click();
			Thread.sleep(3000);

			driver.findElement(By.xpath("//a[@href=\"javascript:window.close();\"]")).click();
			wlib.switchToTabonURL(driver,"DetailView&module");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
			String header11 = driver.findElement(By.xpath("//td[text()='Task No']/following-sibling::td[@class=\"dvtCellInfo\"]")).getText();
			System.out.println(header11+" Project task is created successfully");
			  WebElement sign_out = driver.findElement(By.xpath("//td[@style='padding-bottom: 1em;']"));
	 			Actions act=new Actions(driver);
	 			act.moveToElement(sign_out).perform();
	 			driver.findElement(By.xpath("//a[contains(text(),'Sign Out')]")).click();
	 			driver.quit();

			
	}

}
