
package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pagesData.PageHomePage;
import pagesData.PageLoginPage;
import testBase.Base;

public class TestLoginPage extends Base {
 PageLoginPage loginPage;
 PageHomePage homePage;
	public TestLoginPage(){
		super();
			
 }

	@BeforeMethod
	public void setup() {
		initializaion();
		loginPage = new PageLoginPage();
			
	}
	@Test(priority =1 )	
	public void validateLogoTitleTest() {
		String title = loginPage.ValidateLoginPageTitle();
		Assert.assertEquals(title,"Free CRM software for customer relationship management, sales, and support.");		
	}
	@Test(priority =2 )	
	public void validateLogoImageTest() {
		boolean flag = loginPage.ValidateMainPageTittle();
		Assert.assertTrue(flag);
	}

	@Test(priority=3)	
		public void loginPageTest() {
	homePage = loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
	
			}
	
	@AfterMethod
	public void teardown() {
		driver.quit();
		
	}
	
	
	
}





