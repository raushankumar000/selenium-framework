package ElementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VadlidationofContactsAndOrganistatio0n {
	public VadlidationofContactsAndOrganistatio0n(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//span[@class='dvHeaderText']")
private WebElement savelinkvalorga;
	@FindBy(xpath = "//span[@class='dvHeaderText']")
	WebElement SavelinkContact;
	public WebElement getSavelinkvalorga() {
		return savelinkvalorga;
	}
	public WebElement getSavelinkContact() {
		return SavelinkContact;
	}
	
}
