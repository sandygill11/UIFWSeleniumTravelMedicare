package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageclasses.CommonMenuPageLinks;
import pageclasses.EnquiryPage;

public class EnquiryTest extends BaseTest {

	@Test
	public void enquiryHeadingTest() {

		CommonMenuPageLinks pageLinks = new CommonMenuPageLinks(driver);
		pageLinks.clickEnqiry();

		EnquiryPage ep = new EnquiryPage(driver);

		String actualHeading = ep.getEnquiryHeading();
		String expectedHeading = "Enquiry with Us";

		Assert.assertEquals(actualHeading, expectedHeading);

	}

}
