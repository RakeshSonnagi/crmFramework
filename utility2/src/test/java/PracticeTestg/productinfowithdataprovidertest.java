package PracticeTestg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
 import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class productinfowithdataprovidertest {
	@Test(dataProvider = "getData")
	public void  getproductinfotest(String Brandname,String Productname) throws InterruptedException
	{
		WebDriver driver= new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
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
	public Object[][] getData()
	{
		Object[][] objArr = new Object[3][2];
		objArr[0][0]="iphone";
		objArr[0][1]="Apple iPhone 15 (128 GB) - Black";

		objArr[1][0]="iphone";
		objArr[1][1]="Apple iPhone 15 (128 GB) - Pink";
		
		objArr[2][0]="iphone";
		objArr[2][1]="Apple iPhone 15 (128 GB) - Blue";
       
		return objArr;
		
	}
}
