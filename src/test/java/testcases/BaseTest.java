package testcases;

import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.MediaEntityBuilder;

import managers.DriverManager;
import utils.BaseUtils;
import utils.ReportUtils;

public class BaseTest {
	WebDriver driver;

	@BeforeSuite
	protected void init() throws IOException {
		ReportUtils.initReport();
	}

	@BeforeMethod
	public void initBrowserDriver(Method method) throws IOException {

		ReportUtils.createTest(method.getName());
		String browser = BaseUtils.getConfigValue("browser");

		switch (browser.toLowerCase()) {
		case "chrome":
			DriverManager.setDriver(new ChromeDriver());
			// driver = new ChromeDriver();
			break;

		case "firefox":
			driver = new FirefoxDriver();

			break;

		case "edge":
			driver = new EdgeDriver();

			break;

		case "safari":
			driver = new SafariDriver();
			break;

		default:
			System.out.println("Browser not supported");
			break;
		}

		ReportUtils.getLog().info(browser + " was successfully launched !!");
		DriverManager.getDriver().manage().window().maximize();
		ReportUtils.getLog().info("Window is maximised");
		DriverManager.getDriver().navigate().to(BaseUtils.getConfigValue("url"));
		ReportUtils.getLog().info("Url launched : " + BaseUtils.getConfigValue("url"));
	}

	@AfterMethod
	public void endTest(ITestResult result) throws IOException {

		if (result.getStatus() == ITestResult.FAILURE) {
			ReportUtils.getLog().fail(result.getThrowable(),
					MediaEntityBuilder.createScreenCaptureFromPath(BaseUtils.getScreenShotPath(driver,
							result.getInstance().getClass().getSimpleName() + "." + result.getMethod().getMethodName()))
							.build());

		} else if (result.getStatus() == ITestResult.SUCCESS) {
			ReportUtils.getLog().pass("Test passed");
		} else if (result.getStatus() == ITestResult.SKIP) {
			ReportUtils.getLog().skip("Test skipped");
		}

		DriverManager.quitDriver();
		ReportUtils.getLog().info("Browser closed");
	}

	@AfterSuite
	protected void tearDown() {
		ReportUtils.generateReport();
	}

}
