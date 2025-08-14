package pageclasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CommonMenuPageLinks extends BasePage {

//	public CommonMenuPageLinks(WebDriver driver) {
//		super(driver);
//	}

	private By Enquiry_Xpath = By.xpath("//*[@id='navbarSupportedContent']/ul/li[2]/a");

	public void clickEnqiry() {
		pageActions.click(Enquiry_Xpath, "Enqiry Button");

	}
}
