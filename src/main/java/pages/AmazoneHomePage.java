package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AmazoneHomePage {
	
	protected WebDriver driver;
	private By signInLink= By.xpath("//span[text()='Hello, sign in']");
	
	
	public AmazoneHomePage(WebDriver driver) {
	 	this.driver=driver;}
	
	public void clickSignIn() {
		driver.findElement(signInLink).click();
	}

}
