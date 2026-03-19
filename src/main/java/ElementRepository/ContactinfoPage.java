package ElementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactinfoPage {
	public ContactinfoPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(name = "lastname")
	private WebElement Lastname;
	@FindBy(name = "button")
	private WebElement Savelink;
	@FindBy(linkText = "Contacts")
	
	private WebElement linktextContacts;
	@FindBy(xpath = "//img[@src='themes/softed/images/btnL3Add.gif']")
private	WebElement Contactlookup;
	public WebElement getContactlookup() {
		return Contactlookup;
	}
	public WebElement getLastname() {
		return Lastname;
	}
	public WebElement getSavelink() {
		return Savelink;
	}
	public WebElement getLinktextContacts() {
		return linktextContacts;
	}
	
	
	
}

