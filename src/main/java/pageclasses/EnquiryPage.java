package pageclasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EnquiryPage extends BasePage {


//
//	public EnquiryPage(WebDriver driver) {
//		super(driver);
//		// TODO Auto-generated constructor stub
//	}

	By Enquiry_Xpath = By.xpath("//*[@id='page-content']/div/div/div/form/span[2]");

	public String getEnquiryHeading() {
		return pageActions.getText(Enquiry_Xpath, "Enquiry Heading");
	}

}
