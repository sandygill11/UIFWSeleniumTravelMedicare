package testcases;

import org.testng.annotations.Test;

import java.util.Map;

import org.testng.Assert;

import pageclasses.CommonMenuPageLinks;
import pageclasses.EnquiryPage;
import utils.TestDataHolder;

public class EnquiryTest extends BaseTest {

	@Test
	public void enquiryHeadingTest() {

		Map<String, String> data = TestDataHolder.getTestData();

		CommonMenuPageLinks pageLinks = new CommonMenuPageLinks();
		pageLinks.clickEnqiry();

		EnquiryPage ep = new EnquiryPage();

		ep.enterName(data.get("name"));
		ep.enterEmail(data.get("email"));
		ep.enterPhone(data.get("number"));

		String actualHeading = ep.getEnquiryHeading();
		String expectedHeading = "Enquiry with Us";

		Assert.assertEquals(actualHeading, expectedHeading);

	}

}
