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

public class createsalesorderwithproducttestcase15 {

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
			 
			//read the script dta from excel file
			String orgname =elib.getDataFromExcel("salesorder",1,1)+randomint;
			String subject =elib.getDataFromExcel("salesorder",1,2)+randomint;
			String status =elib.getDataFromExcel("salesorder",1,3);
			String invoicestatus =elib.getDataFromExcel("salesorder",1,4);
			String bill =elib.getDataFromExcel("salesorder",1,5);

			String ship =elib.getDataFromExcel("salesorder",1,6);
 			String productname =elib.getDataFromExcel("salesorder",1,8);


		     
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
			driver.findElement(By.linkText("Organizations")).click();
			driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
			driver.findElement(By.name("accountname")).sendKeys(orgname);
			driver.findElement(By.xpath("(//input[@type=\"radio\"])[2]")).click();
			driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
			
			//driver.switchTo().alert().accept();
			WebElement header = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
			System.out.println(header.getText());
			
			WebElement org_name = driver.findElement(By.id("mouseArea_Organization Name"));
			System.out.println(org_name.getText());
			
			String Header=header.getText();
			//String org_name1=org_name.getText();
			if(Header.contains(orgname))
			{
		      System.out.println("organization name and header name both are same ");		
			}
			else
			{
				
			}
			
			String actualname = driver.findElement(By.id("dtlview_Organization Name")).getText();
			
			if(actualname.contains(orgname))
			{
				System.out.println("organization name is perfect");
			}
			WebElement More = driver.findElement(By.xpath("//a[text()='More']"));
			wlib.mousemoveonElement(driver, More);
			driver.findElement(By.xpath("//a[@name=\"Sales Order\"]")).click();	
			driver.findElement(By.xpath("//img[@title=\"Create Sales Order...\"]")).click();
			driver.findElement(By.name("subject")).sendKeys(subject);
			WebElement s1 = driver.findElement(By.xpath("//select[@name=\"sostatus\"]"));
			wlib.selectByVisibleText(s1, status);
			driver.findElement(By.xpath("(//img[@src=\"themes/softed/images/select.gif\"])[4]")).click();
			wlib.switchToTabonURL(driver,"Accounts&action");
			Thread.sleep(3000);
			driver.findElement(By.id("search_txt")).sendKeys(orgname);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@name=\"search\"]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[@href=\"javascript:window.close();\"]")).click();
			wlib.switchToAlertandAccept(driver);
			System.out.println(driver.getTitle());
			wlib.switchToTabonURL(driver,"SalesOrder&action");
			Thread.sleep(3000);

			WebElement s2 = driver.findElement(By.xpath("//select[@name='invoicestatus']"));
			wlib.selectByVisibleText(s2, invoicestatus);
			WebElement ele2 = driver.findElement(By.xpath("//b[text()='Terms & Conditions']"));
			wlib.scrollToelement(driver, ele2);
			driver.findElement(By.xpath("//textarea[@name=\"bill_street\"]")).sendKeys(bill);
			driver.findElement(By.xpath("//textarea[@name=\"ship_street\"]")).sendKeys(ship);
			//driver.findElement(By.xpath("//input[@name=\"account_name\"]")).sendKeys(orgname);
			WebElement ele3 = driver.findElement(By.xpath("//select[@onchange=\"QCreate(this);\"]"));
			wlib.scrollToelement(driver, ele3);
			WebElement s3 = driver.findElement(By.xpath("//select[@onchange=\"QCreate(this);\"]"));
			s3.click();
			Thread.sleep(2000);
			
			
			wlib.selectByIndex(ele3,13);
			driver.findElement(By.name("productname")).sendKeys(productname);
			driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
			String header1 = driver.findElement(By.xpath("//span[@class=\"lvtHeaderText\"]")).getText();
			System.out.println(header1);
			String actualproducrname = driver.findElement(By.xpath("//td[text()='Product No']/following-sibling::td[@class=\"dvtCellInfo\"]")).getText();
             if(header1.contains(actualproducrname))	
             {
            	 System.out.println("sales oreder created succesfully for perticluta product ");
             }
             WebElement sign_out = driver.findElement(By.xpath("//td[@style='padding-bottom: 1em;']"));
 			Actions act=new Actions(driver);
 			act.moveToElement(sign_out).perform();
 			driver.findElement(By.xpath("//a[contains(text(),'Sign Out')]")).click();
 			driver.quit();
	}

}
