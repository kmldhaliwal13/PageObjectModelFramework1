package pagesData;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import testBase.Base;

public class PageContactPage extends Base{
    @FindBy(xpath = "//td[contains(text(),'Contacts')]")
	WebElement ContactpageTitle;
 
    @FindBy(id = "first_name")
	WebElement FirstName;
    @FindBy(id = "surname")
	WebElement LastName;             
	 @FindBy(name = "client_lookup")
		WebElement CompanyName;
	 @FindBy(xpath = "//input[@class='button']")
		WebElement SaveButton;

public PageContactPage() {
PageFactory.initElements(driver,this);
}
public boolean VerifyContactsPageTitle() {
	return ContactpageTitle.isDisplayed();	
}
public void SeletctOnentact(String name) {
	driver.findElement(By.xpath( "//a[text()='"+name+"']/parent::td/preceding-sibling::td/input[@name='contact_id']"));
		    
}

public void CreateNewContact(String title, String fname,String LName,String ComName) {
	Select select = new Select(driver.findElement(By.name("title")));
	FirstName.sendKeys(fname);
	LastName.sendKeys(LName);
	CompanyName.sendKeys(ComName);
	SaveButton.click();
}

}
