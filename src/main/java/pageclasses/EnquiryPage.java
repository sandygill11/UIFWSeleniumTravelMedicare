package pageclasses;

import org.openqa.selenium.By;

public class EnquiryPage extends BasePage {

//
//	public EnquiryPage(WebDriver driver) {
//		super(driver);
//		// TODO Auto-generated constructor stub
//	}

	By Enquiry_Xpath = By.xpath("//*[@id='page-content']/div/div/div/form/span[2]");
	By Name_Xpath = By.xpath("//*[@name='name']");
	By Email_Xpath = By.xpath("//*[@type='email']");
	By Phone_Xpath = By.xpath("//*[@type='number']");

	public String getEnquiryHeading() {
		return pageActions.getText(Enquiry_Xpath, "Enquiry Heading");
	}

	public String enterName(String name) {
		return pageActions.typeData(Name_Xpath, name, "Name Field");
	}

	public String enterEmail(String email) {
		return pageActions.typeData(Email_Xpath, email, "Email Field");
	}

	public String enterPhone(String number) {
		return pageActions.typeData(Phone_Xpath, number, "Phone Field");
	}

}
