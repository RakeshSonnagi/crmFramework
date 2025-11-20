package webDriverutilityTestcases;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.webdriverutility.javautility;
import com.comcast.crm.generic.webdriverutility.webDriverutility;
import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;

public class createproductTestcase11 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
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
			String productname =elib.getDataFromExcel("product",1,1)+randomint;
		     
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
		
			wlib.waitForPageLoad(driver);
			driver.findElement(By.name("user_name")).sendKeys(USERNAME);
			driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
			driver.findElement(By.id("submitButton")).click();
			driver.findElement(By.xpath("//a[text()='Products']")).click();
			driver.findElement(By.xpath("//img[@title='Create Product...']")).click();
			driver.findElement(By.name("productname")).sendKeys(productname);
			driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
			String header = driver.findElement(By.xpath("//span[@class=\"lvtHeaderText\"]")).getText();
			System.out.println(header);
			String actualpriductnum = driver.findElement(By.xpath("//td[text()='Product No']/following-sibling::td[@class=\"dvtCellInfo\"]")).getText();
			System.out.println(actualpriductnum);
			if(header.contains(actualpriductnum))
			{
				System.out.println("product is created successfully");
			}
			driver.quit();
			
	}

}
