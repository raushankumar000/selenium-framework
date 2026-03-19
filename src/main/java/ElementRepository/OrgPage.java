package ElementRepository;

import java.awt.print.PageFormat;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrgPage {
	public OrgPage(WebDriver driver)
	{
	PageFactory.initElements(driver, this);
	}
	@FindBy(linkText = "Organizations")
private	WebElement orgnizationLink;
	public WebElement getOrgnizationLink() {
		return orgnizationLink;
	}
	

}
