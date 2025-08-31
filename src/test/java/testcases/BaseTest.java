package testcases;

import org.testng.annotations.AfterMethod;
import org.testng.Assert;
import java.io.IOException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.MediaEntityBuilder;

import managers.DriverManager;
import utils.BaseUtils;
import utils.DBUtils;
import utils.ReportUtils;
import utils.TestDataHolder;

public class BaseTest {
	WebDriver driver;

	@BeforeSuite
	protected void init() throws IOException {
		ReportUtils.initReport();
	}

	@BeforeMethod
	public void initBrowserDriver(Method method) throws IOException, SQLException {

		DBUtils.establishConnection();
		TestDataHolder.setTestData(getDataMap(method));
		ReportUtils.createTest(method.getName());
		String browser = BaseUtils.getConfigValue("browser");

		switch (browser.toLowerCase()) {
		case "chrome":
			DriverManager.setDriver(new ChromeDriver());
			// driver = new ChromeDriver();
			break;

		case "firefox":
			DriverManager.setDriver(new FirefoxDriver());
			// driver = new FirefoxDriver();
			break;

		case "edge":
			DriverManager.setDriver(new EdgeDriver());
			// driver = new EdgeDriver();
			break;

		case "safari":
			DriverManager.setDriver(new SafariDriver());
			// driver = new SafariDriver();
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
		ReportUtils.removeTest();
		TestDataHolder.clear();
		DBUtils.closeConnection();
	}

	@AfterSuite
	protected void tearDown() {
		ReportUtils.generateReport();
	}

	public synchronized Map<String, String> getDataMap(Method method) throws SQLException {

		String testData = DBUtils.getTestDataForMethod(method.getName());

		if (testData == null || testData.isEmpty()) {
			throw new SkipException("no data is available for this test case : " + method.getName());
		}

		String[] keyValuePairs = testData.split("\\|");

		Map<String, String> testDataMap = new HashMap<>();

		for (String pair : keyValuePairs) {
			String[] entry = pair.split(":");

			if (entry.length == 2 && !entry[0].trim().isEmpty() && !entry[1].trim().isEmpty()) {
				testDataMap.put(entry[0].trim(), entry[1].trim());
			} else {
				throw new SkipException("Invalid test data format. " + "Expected 'key : value', but found: " + pair);
			}

		}

		return testDataMap;

	}

}
