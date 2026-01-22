package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AmazoneLoginPage {
	
	protected WebDriver driver;
	
	private By emailField = By.name("email");
	private By continueBtn = By.xpath("//input[@type='submit']");
	private By forgotPasswordLink = By.id("auth-fpp-link-bottom");
	
	public AmazoneLoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void enterEmail(String email) {
		driver.findElement(emailField).sendKeys(email);
	}
	
	public void clickContinue() {
		driver.findElement(continueBtn).click();
	}
	
	public void forgotPasswordLink() {
		driver.findElement(forgotPasswordLink).click();
	}

}
