package ElementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	public Homepage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
@FindAll({@FindBy(linkText="Contacts"),@FindBy(xpath="//a[@href='index.php?module=Contacts&action=index']")})
private WebElement contactslink;
@FindBy(linkText = "Organizations")
private WebElement organization;
@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
private WebElement administrtor;
@FindBy(linkText = "Sign Out")
private WebElement singout;
public WebElement getContactslink() {
	return contactslink;
}
public WebElement getOrganization() {
	return organization;
}
public WebElement getAdministrtor() {
	return administrtor;
}
public WebElement getSingout() {
	return singout;
}

}
