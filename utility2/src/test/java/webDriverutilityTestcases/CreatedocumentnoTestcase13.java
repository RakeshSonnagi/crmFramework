package webDriverutilityTestcases;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.webdriverutility.javautility;
import com.comcast.crm.generic.webdriverutility.webDriverutility;
import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;

public class CreatedocumentnoTestcase13 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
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
			String title =elib.getDataFromExcel("product",2,4)+randomint;
		 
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
			driver.findElement(By.xpath("//a[text()='Documents']")).click();
			driver.findElement(By.xpath("//img[@title=\"Create Document...\"]")).click();
			driver.findElement(By.name("notes_title")).sendKeys(title);
			WebElement ele = driver.findElement(By.xpath("//td[contains(text(),'Version')]"));
			wlib.scrollToelement(driver,ele);
 			driver.findElement(By.name("filename")).sendKeys("D:/p1/read.xlsx");
			driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
			String text = driver.findElement(By.xpath("//td[text()='Document No']/following-sibling::td[@class=\"dvtCellInfo\"]")).getText();
			System.out.println(text);
              String header = driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
              if(header.contains(text))
              {
            	  System.out.println("Document number is verified");
              }
              driver.quit();
              
		

	}

}
