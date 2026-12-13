package base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.ExtentManager;
import utils.ScreenshotUtil;

public class BaseTest {
	
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports report;
	protected ExtentTest test;
	
	@BeforeMethod
	public void setUp(Method method) {
		// Reporting setup
		report = ExtentManager.getInstance();
		test = report.createTest(method.getName());
		
		// Playwright setup
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
				.setHeadless(false).setSlowMo(1000));
		page = browser.newPage();
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) {
		// Reporting logic based on test result
		if (result.getStatus() == ITestResult.FAILURE) {
			test.fail(result.getThrowable());
			
			// Capture screenshot on failure and attach to report
			String screenshotPath = ScreenshotUtil.takeScreenshot(page, result.getName());
			//System.out.println("Screenshot saved at: " + screenshotPath);
			String projectPath = System.getProperty("user.dir");
			//System.out.println("Project path: " + projectPath);
			String absoluteScreenshotPath = projectPath + "/" + screenshotPath;
			//System.out.println("Absolute screenshot path: " + absoluteScreenshotPath);
			test.addScreenCaptureFromPath(absoluteScreenshotPath);
			
		} else if (result.getStatus() == ITestResult.SUCCESS) {
			test.pass("Test passed");
			
		} else if (result.getStatus() == ITestResult.SKIP) {
			test.skip("Test skipped");			
		}
		
		report.flush(); // Flush the report to write the results to the file
		
		// Close browser and Playwright instances to free up resources
		if (browser != null) browser.close();
		if (playwright != null) playwright.close();
	}

}
