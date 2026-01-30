package pagesData;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testBase.Base;

public class PageLoginPage extends Base{
	//page factory
	@FindBy(name="username")
	WebElement Username;
	
	@FindBy(name="password")
	WebElement Password;
	
	@FindBy(xpath = "//input[@type=\"submit\"]")
	WebElement LoginButton;

	@FindBy(xpath = "//a[contains(text(),'Sign Up')]")
	WebElement SignUpButton;
	@FindBy(xpath= "//a[@class='navbar-brand']")
	WebElement LogoCheck;
	//initialization The page Objects
	public PageLoginPage() { 
		PageFactory.initElements(driver, this);
	}	
	//Actions
	public String ValidateLoginPageTitle() {
		return driver.getTitle();
		
	}
	public boolean ValidateMainPageTittle() {
	return LogoCheck.isDisplayed();
	}
	public PageHomePage login(String un,String pwd) {
		Username.sendKeys(un);
		Password.sendKeys(pwd);
		new WebDriverWait(driver, Duration.ofSeconds(10))
	    .until(ExpectedConditions.invisibilityOfElementLocated(By.id("preloader")));

		LoginButton.click();
	return new PageHomePage();	
		
	}
	
}
