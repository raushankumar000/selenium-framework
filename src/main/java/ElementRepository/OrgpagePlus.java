package ElementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrgpagePlus {
	public OrgpagePlus(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//img[@alt='Create Organization...']")
	WebElement plusorgplus;
	public WebElement getPlusorgplus() {
		return plusorgplus;
	}

}
