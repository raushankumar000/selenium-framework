package ElementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HeaderInfoPage {
	
public HeaderInfoPage(WebDriver driver)
{
	PageFactory.initElements(driver, this);
}
@FindBy(linkText = "Organizations")
private WebElement organization;
public WebElement getOrganization() {
	return organization;
	
}

}
