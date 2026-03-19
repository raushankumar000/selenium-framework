package ElementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LastName {
	public LastName(WebDriver driver)
	
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="lastname")
	private WebElement lastnamelink;
	public WebElement getLastnamelink() {
		return lastnamelink;
	}
	

}
