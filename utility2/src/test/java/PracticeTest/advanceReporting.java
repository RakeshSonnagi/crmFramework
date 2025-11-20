package PracticeTest;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class advanceReporting extends Baseutility.Baseclass {

	
	@Test
	public void createcontact()
	{
		//spark report config
		ExtentSparkReporter spark= new ExtentSparkReporter("./Advance report/report.html");
		spark.config().setDocumentTitle("CRM Test suite Results");
		spark.config().setReportName("CRM reporter");
		spark.config().setTheme(Theme.DARK);
		//add environment information and create
		ExtentReports report= new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os","windows - 10");
		report.setSystemInfo("Browser", "chrome-10");
		//
		ExtentTest test= report.createTest("create contact test");
		
		test.log(Status.INFO,"Login to app");
		test.log(Status.INFO, "navigate to contact page");
		test.log(Status.INFO,"create contact");
		if("HDFC".equals("HDFC"))
		{
			test.log(Status.PASS, "comtact is created");
			
		}
		else
		{
			test.log(Status.FAIL, "contact is not created");
		}
		report.flush();
		
	}
}
