package PracticeTestg;

import java.io.IOException;
import java.time.Duration;
 
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
 import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.generic.fileutility.Excelutility;



public class dataproviderromexcel {
	@Test(dataProvider = "getData")
	public  void   getproductinfoexcelTest( String Brandname,String Productname) throws InterruptedException
	{
		WebDriver driver=  new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		//driver.findElement(By.xpath("//button[@type='submit']")).click();
		//search product
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(Brandname,Keys.ENTER);
		//capture product information
		String x="//span[text()='"+Productname+"']/../../../../descendant::span[@class='a-price-whole']";
		String price = driver.findElement(By.xpath(x)).getText();
		System.out.println(price);
		driver.quit();
		Thread.sleep(3000);
	
	}
	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException
	{
		
		 Excelutility elib= new Excelutility();
		 int rowcount = elib.GetRowcount("mobile");
		 
		 Object[][] objArr = new Object[rowcount][2];
		 for(int i=1; i<rowcount; i++)
		 {
			objArr[i][0]= elib.getDataFromExcel("mobile",i, 0);
			objArr[i][1]=elib.getDataFromExcel("mobile",i, 1);
		 }
		 return objArr;
		 
	
	}

	

}
