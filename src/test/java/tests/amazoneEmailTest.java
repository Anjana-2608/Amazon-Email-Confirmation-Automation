package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.*;
import utils.EmailUtils;

public class amazoneEmailTest extends BaseTest {

	@Test
	public void verifyConfirmationEmail() throws Exception {
		
		String email = "kashyapanjana292901@gmail.com";
		String appPassword = "bccs pmhs cfko bpgz";
        String expectedSubject = "amazon.in: Password recovery";
		
		AmazoneHomePage home = new AmazoneHomePage(driver);
		AmazoneLoginPage login = new AmazoneLoginPage(driver);
		AmazoneForgotPasswordPage forgot = new AmazoneForgotPasswordPage(driver);
		
		home.clickSignIn();
		login.enterEmail(email);
		login.clickContinue();
		login.forgotPasswordLink();
		forgot.submitEmailRequired(email);
		
		String resetLink = EmailUtils.fetchResetPasswordLink(email, appPassword, expectedSubject);
		
		Assert.assertNotNull(resetLink,"Reset password email not received");
		
		driver.navigate().to(resetLink);
		
		Assert.assertTrue(forgot.isResetPageDisplayed(),"Reset password page not displayed");
		
		
		
		
	}
}
