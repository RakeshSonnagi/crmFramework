package webDriverutilityTestcases;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.webdriverutility.webDriverutility;
import com.comcast.generic.fileutility.Excelutility;
import com.comcast.generic.fileutility.Fileutility;

public class Testcase6 {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		// read the data from properties files
		Fileutility flib = new Fileutility();
		Excelutility elib = new Excelutility();
		webDriverutility wlib = new webDriverutility();

		String BROWSER = flib.getDataFromPropertiesFile("browser");
		String URL = flib.getDataFromPropertiesFile("url");
		String USERNAME = flib.getDataFromPropertiesFile("username");
		String PASSWORD = flib.getDataFromPropertiesFile("password");
		//

		// Generate random number
		Random random = new Random();
		int randomint = random.nextInt(3000);

		// read the script dta from excel file

		String orgname = elib.getDataFromExcel("contact", 4, 3) + randomint;
		String industry = elib.getDataFromExcel("contact", 4, 4);
		String type = elib.getDataFromExcel("contact", 4, 5);
		String phone = elib.getDataFromExcel("contact", 4, 6);

		String Lastname = elib.getDataFromExcel("contact", 4, 2) + randomint;

		WebDriver driver = null;

		if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();

		} else if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}

		// login to application
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
		driver.findElement(By.name("accountname")).sendKeys(orgname);

		WebElement industrydropdown = driver.findElement(By.name("industry"));
		wlib.selectByVisibleText(industrydropdown, industry);

		WebElement typedropdown = driver.findElement(By.name("accounttype"));
		wlib.selectByVisibleText(typedropdown, type);

		driver.findElement(By.xpath("(//input[@type=\"radio\"])[2]")).click();

		driver.findElement(By.id("phone")).sendKeys(phone);
		driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();

		// driver.switchTo().alert().accept();
		WebElement header = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
		System.out.println(header.getText());

		WebElement org_name = driver.findElement(By.id("mouseArea_Organization Name"));
		System.out.println(org_name.getText());

		String Header = header.getText();
		// String org_name1=org_name.getText();=
		if (Header.contains(orgname)) {
			System.out.println(orgname + "  organization name and header name both are same ");
		} else {

		}

		String actulaindustry = driver.findElement(By.id("dtlview_Industry")).getText();

		if (actulaindustry.equals(industry)) {
			System.out.println(industry + " Information is pass");
		} else {
			System.out.println(industry + " Infornamin is fail");
		}

		String actualType = driver.findElement(By.id("dtlview_Type")).getText();
		if (actualType.equals(type)) {
			System.out.println(type + " Information is pass");
		} else {
			System.out.println(type + "Information is fail");
		}
		String phnno = driver.findElement(By.xpath("//span[@id=\"dtlview_Phone\"]")).getText();
		if (phnno.contains(phone)) {
			System.out.println("Phone number verified");
		} else {
			System.out.println("Phone number not verified");
		}

		driver.findElement(By.xpath("//a[contains(text(),'Contacts')]")).click();
		driver.findElement(By.xpath("//img[@title=\"Create Contact...\"]")).click();
		driver.findElement(By.name("lastname")).sendKeys(Lastname);
		driver.findElement(By.xpath("//img[@src=\"themes/softed/images/select.gif\"]")).click();
		wlib.switchToTabonURL(driver, "module=Accounts");
		Thread.sleep(2000);
		driver.findElement(By.id("search_txt")).sendKeys(orgname);
		Thread.sleep(2000);
		driver.findElement(By.name("search")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@href='javascript:window.close();']")).click();

		wlib.switchToTabonURL(driver, "Contacts&action");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		String actorg = driver.findElement(By.id("mouseArea_Organization Name")).getText();
		if (actorg.contains(orgname)) {
			System.out.println("Contact is created successfully with organization");
		} else {
			System.out.println("contact is not creates successfully");
		}

		WebElement sign_out = driver.findElement(By.xpath("//td[@style='padding-bottom: 1em;']"));
		wlib.mousemoveonElement(driver, sign_out);

		driver.findElement(By.xpath("//a[contains(text(),'Sign Out')]")).click();
		driver.quit();

	}

}
