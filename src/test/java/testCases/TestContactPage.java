package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pagesData.PageContactPage;
import pagesData.PageHomePage;
import pagesData.PageLoginPage;
import testBase.Base;
import utilities.TestUtill;

public class TestContactPage extends Base{
	PageLoginPage login;
	PageHomePage homepage;
	TestUtill testutill;
	PageContactPage contactspage;
	String sheetName = "Sheet1";
	
	public TestContactPage() {
		super();
		
	}
	@BeforeMethod
	public void SetUp() {
		initializaion();
		login = new PageLoginPage();
		contactspage = new PageContactPage();
		testutill = new TestUtill();
		homepage = login.login(prop.getProperty("username"),prop.getProperty("password"));
		testutill.switchtoFrame();
		contactspage =  homepage.ClickContactsLink();
		
	 
	}
	
	@Test(priority = 1)
	public void VerifyContactsPageTitleTest() {
	Assert.assertTrue(contactspage.VerifyContactsPageTitle(),"Contacts label is missing on page");
		}
			

	@Test(priority = 2)
	public void VerifySelectContactTest() {
		contactspage.SeletctOnentact("Test 1");
	}
	@DataProvider
	public Object getCRMTestData() {
	Object data[][] = TestUtill.getTestData(sheetName);
	return data;
	}
	@Test(priority = 3,dataProvider= "getCRMTestData")
		public  void ValidateCreateNewTest(String title, String firstname,String lastname, String company) {
			homepage.ClickOnNewContactsLink();
			//contactspage.CreateNewContact("Mr.","Steeve","TC","Apple");	
			contactspage.CreateNewContact(title, firstname, lastname, company);
			}
	
	@AfterMethod
	public void teardown() {
		driver.quit();
		
	}
}
