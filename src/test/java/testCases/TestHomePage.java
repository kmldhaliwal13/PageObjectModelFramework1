
package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


import pagesData.PageContactPage;
import pagesData.PageHomePage;
import pagesData.PageLoginPage;
import testBase.Base;
import utilities.TestUtill;

public class TestHomePage extends Base{
	PageLoginPage login;
	PageHomePage homepage;
	TestUtill testutill;
	PageContactPage contactspage;
	
	public TestHomePage() {
		super();
		
	}
	@BeforeMethod
	public void SetUp() {
		initializaion();
		login = new PageLoginPage();
		contactspage = new PageContactPage();
		testutill = new TestUtill();
		homepage = login.login(prop.getProperty("username"),prop.getProperty("password"));
	 
	
	}
	
	@Test(priority = 1)
	public void VerifyHomePageTitleTest() {
		String Title = homepage.VerifyHomePageTitle();
		Assert.assertEquals(Title,"CRMPRO","HomePage title not matched");	
		}
	@Test(priority = 2)
	public void VerifyUserNameTest() {
		testutill.switchtoFrame();
		Assert.assertTrue(homepage.ClickUserNameLink());
		
	}
	@Test(priority = 3)
	public void VerifyContactsLinkTest() {
		testutill.switchtoFrame();
		contactspage = homepage.ClickContactsLink();
	}
	@AfterMethod
	public void teardown() {
		driver.quit();
		
	}
}
