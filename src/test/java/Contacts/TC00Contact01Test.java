package Contacts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ElementRepository.ContactinfoPage;
import ElementRepository.VadlidationofContactsAndOrganistatio0n;
import GenericUtility.BaseClass;
import GenericUtility.ExcelUtility;

@Listeners(GenericUtility.ListenersImplements.class)
public class TC00Contact01Test  extends BaseClass{
	@Test
	public void CreateContact() throws EncryptedDocumentException, IOException
	{
	//navigate to contacts link
	ContactinfoPage info=new ContactinfoPage(driver);
	info.getLinktextContacts().click();
	//click on contact look up image
	info.getContactlookup().click();
	//Create contact with mandatory field
	ExcelUtility excell=new ExcelUtility();
	String contacts = excell.toreadTheDataFromExcel("Contacts", 1, 2);
	info.getLastname().sendKeys(contacts);
	//save and verify
	info.getSavelink().click();
	//To verify and save
	//Assert.fail();
ContactinfoPage contactifo=new ContactinfoPage(driver);
contactifo.getSavelink();
//To verify 
VadlidationofContactsAndOrganistatio0n valid=new VadlidationofContactsAndOrganistatio0n(driver);
String contact = valid.getSavelinkContact().getText();
Assert.assertTrue(contact.contains(contacts));
}
}