package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AmazoneForgotPasswordPage {
	
	protected WebDriver driver;
	
	private By emailInput = By.xpath("//input[@name='email']");
	private By continueBtn = By.xpath("(//input[@id='continue'])[1]");
	 private By denyButton = By.name("customerResponseDenyButton");
	 
	 public AmazoneForgotPasswordPage(WebDriver driver) {
			this.driver=driver;
		}
	
	public void submitEmailRequired(String email) {
		WebElement field = driver.findElement(emailInput);
		String value = field.getAttribute("value");
		
		if (value == null || value.isEmpty()) {
			field.sendKeys(email);
		} 
		driver.findElement(continueBtn).click();
	}
	
	public boolean isResetPageDisplayed() {
		return driver.findElement(denyButton).isDisplayed();
	}
	

}
