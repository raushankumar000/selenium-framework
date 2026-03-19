package GenericUtility;
/*This class consists of methods such as maximize,minimize,implicitwait,
 * Explicitwait,Handle Frames,Handle mouse actions
 * to handle popups,to take Screenshot and to switch between windows 
 * 
 * 
 */

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	/*
	 * This method is used to maximize the browser provided driver
	 */
	public void toMaximize(WebDriver driver) {
		driver.manage().window().maximize();
	}

	/*
	 * This method is used to minimize the browser provided driver
	 */
	public void toMinimize(WebDriver driver) {
		driver.manage().window().minimize();
	}

	/*
	 * This method will wait until the element gets loaded
	 */
	public void toWaitForElement(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}

	/*
	 * This method is used to handle the Explicit wait
	 */
	public void elementToBeClikable(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	/*
	 * This method is used to select the index using select class
	 */
	public void toHandleDropDown(WebElement element, int index) {
		Select select = new Select(element);
		select.selectByIndex(index);
	}

	/*
	 * This method is used to select the value using select class
	 */
	public void toHandleDropDown(WebElement element, String value) {
		Select select = new Select(element);
		select.selectByValue(value);
	}

	/*
	 * This method is used to select the value using visible text using select class
	 */
	public void toHandleDropDown(String value, WebElement element) {
		Select select = new Select(element);
		select.selectByVisibleText(value);
	}

	/*
	 * This method is used to handle the frame by using index
	 */
	public void toHandleFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}

	/*
	 * This method is used to handle the frame by using idor name
	 */
	public void toHandleFrame(WebDriver driver, String id_name) {
		driver.switchTo().frame(id_name);
	}

	/*
	 * This method is used to handle the frame by using element address
	 */
	public void toHandleFrame(WebDriver driver, WebElement ele) {
		driver.switchTo().frame(ele);
	}

	/*
	 * This method is used to come out to the frame
	 * 
	 */
	public void toHandleParentFrame(WebDriver driver) {
		driver.switchTo().parentFrame();
	}

	/*
	 * This method is used to double click provided by web driver and element
	 */
	public void toDoubleClick(WebDriver driver, WebElement ele) {
		Actions action = new Actions(driver);
		action.doubleClick(ele).perform();
	}

	/*
	 * This method is used to Right click provided by web driver and element
	 */
	public void toRightClick(WebDriver driver, WebElement ele) {
		Actions action = new Actions(driver);
		action.contextClick(ele).perform();;
	}

	/*
	 * This method is used to MouseHover click provided by web driver and element
	 */
	public void toMouseHover(WebDriver driver, WebElement ele) {
		Actions action = new Actions(driver);
		action.moveToElement(ele).perform();
	}

	/*
	 * This Method is used to drag and drop by using web driver and 2 elements
	 */
	public void toDragAndDrop(WebDriver driver, WebElement src,WebElement target) {
		Actions action = new Actions(driver);
		action.dragAndDrop(src, target).perform();
	}
	/*
	 * This method is used to accept the alert pop up 
	 */
	public void toHandleAlertpopAccept(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}
	/*
	 * This method is used to dismiss the alert popup
	 */
	public void toHandelAlertDismiss(WebDriver driver)
	{
		driver.switchTo().alert().dismiss();
	}
	/*
	 * This method is used to store the text which is present in alert popup
	 */
	public String toGetTextAlertpopup(WebDriver driver)
	{
		Alert alertpopUp = driver.switchTo().alert();
		String gettext = alertpopUp.getText();
		alertpopUp.dismiss();
		return gettext;
		}
	/*
	 * This method is used to scroll the window provided by driver
	 */
public void javaScriptExecutor(WebDriver driver)
{
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(0,1000)");
}
public void toTakeScreenshot(WebDriver driver,String Screenshot) throws IOException
{
	TakesScreenshot ts=(TakesScreenshot) driver;
	File temp = ts.getScreenshotAs(OutputType.FILE);
	File src=new File("./Errorshots/"+Screenshot+".png");
	FileHandler.copy(temp, src);
	
}
/*
 * This way we can transfer the  control to specific 
 */
public void toSwitchWindow(WebDriver driver,String partialTitle)
{
	//Step 1:Capture all the ids
	Set<String> allids = driver.getWindowHandles();
	//Step 2:Traverse to every window and capture the title
	for(String id:allids)
	{
		@Nullable
		String title = driver.switchTo().window(id).getTitle();
		//Step 3:Capture title captured with partialTitlegiven
		if(title.contains(partialTitle))
			break;
	}
	
}


}
