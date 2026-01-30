package pagesData;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.Base;

public class PageHomePage extends Base {
	
	
     @FindBy(xpath = "//td[contains(text(),'User: Kamaljeet Dhaliwal')]")
    		WebElement usernamelabel;
     
    	@FindBy(xpath = "//a[contains(text(),'Contacts')]")
    	WebElement ContactsLink;
    	@FindBy(xpath = "//a[contains(text(),'New Contact')]")
    	WebElement NewContactsLink;
    	@FindBy(xpath = "//a[contains(text(),'Deals')]")
    	WebElement DealsLink;
    	@FindBy(xpath = "//a[contains(text(),'Tasks')]")
    	WebElement TasksLink;
    	
    	public PageHomePage() {
    	PageFactory.initElements(driver,this);
}
    	public String VerifyHomePageTitle() {
    		return driver.getTitle();
    		
    	}
    
    	public boolean ClickUserNameLink() {
      	    return usernamelabel.isDisplayed();
    	}

   
    	public PageContactPage ClickContactsLink() {
    		ContactsLink.click();
    		return new PageContactPage();
    	}
    	public PageDealsPage clickonDealsLink() {
    		DealsLink.click();
    		return new PageDealsPage();
    		
    	}
    	public PageTasksPage clickonTasksLink() {
    		DealsLink.click();
    		return new PageTasksPage();
    	}
    	
    	public void ClickOnNewContactsLink() {
    		Actions actions = new Actions(driver);
    		actions.moveToElement(ContactsLink).build().perform();
    		NewContactsLink.click();
    	}
    	}


