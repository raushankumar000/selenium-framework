package ElementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOrgPage {
	public CreateOrgPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(name = "accountname")
private	WebElement AccountName;
	@FindBy(name = "industry")
private	WebElement industrydropdown;
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
private	WebElement saveorg;
	@FindBy(name = "accounttype")
private	WebElement TypeDrop;
	
	public WebElement getTypeDrop() {
		return TypeDrop;
	}
	public WebElement getAccountName() {
		return AccountName;
	}
	public WebElement getIndustrydropdown() {
		return industrydropdown;
	}
	public WebElement getSaveorg() {
		return saveorg;
	}
	
	

}
