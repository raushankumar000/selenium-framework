package ElementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public LoginPage(WebDriver driver)
	{ 
		PageFactory.initElements(driver, this);
	}
@FindBy(name="user_name")
 private WebElement nameLink;
@FindAll({@FindBy (name="user_password"),@FindBy(xpath="//input[@type='password']")})
private WebElement passwordText;
@FindBy(id="submitButton")
private WebElement submitlink;
public WebElement getNameLink() {
	return nameLink;
}
public WebElement getPasswordText() {
	return passwordText;
}
public WebElement getSubmitlink() {
	return submitlink;
}

}
