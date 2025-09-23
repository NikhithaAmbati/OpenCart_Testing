package com.qa.opencart.testcases;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.factory.TestBase;
import com.qa.opencart.factory.WebDriverFactory;
import com.qa.opencart.pages.*;
import com.qa.opencart.utilities.Constants;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;

public class LoginPageTest extends TestBase {

    private HomePage homePg;
    private RegistrationPage regPg;
    private LoginPage loginPg;
    private MyAccountPage myAccPg;
    private LogoutPage logoutPg;

    @BeforeClass
    public void pageClassInstantiationSetUp() throws InterruptedException {
        homePg = new HomePage(driver);
        regPg= new RegistrationPage(driver);
        loginPg= new LoginPage(driver);
        myAccPg= new MyAccountPage(driver);
        logoutPg= new LogoutPage(driver);
        ChainTestListener.log("Navigate to login page from home page");
        homePg.navigateToLoginPage();
    }
    @Test(description = "TC01_verify the login page tittle test")
    public void TC01_verify_the_login_page_tittle_test(){
        ChainTestListener.log("TC01_verify the the login page tittle test");
        Assert.assertEquals(loginPg.getLoginPageTittle(), Constants.LOGIN_PAGE_TITLE);
    }
    @Test(description = "TC02_verify the login page url test")
    public void TC02_verify_the_login_page_url_test(){
        ChainTestListener.log("TC02_verify the login page url test");
        Assert.assertTrue(loginPg.getLoginPageURL().contains(Constants.LOGIN_PAGE_FRACTION_URL));
    }
    @Test(description = "TC03_verify the login elements test")
    public void TC03_verify_the_login_elements_test(){
        ChainTestListener.log("TC03_verify the login elements test");
        Assert.assertTrue(loginPg.isLoginBreadCrumbExits(),"login breadcrumb doesn't exists");
        Assert.assertTrue(loginPg.isNewCustomerHeaderExists(),"new customer header doesn't exists");
        Assert.assertTrue(loginPg.isReturningCustomerHeaderExits(),"Returning customer header doesn't exists");
    }
    @Test(description = "TC04_verify navigate to register page from login page")
    public void TC04_verify_navigate_to_register_page_from_login_page_test() throws InterruptedException {
        ChainTestListener.log("TC04_verify navigate to register page from login page");
        loginPg.clickNewCustomerContinuebtn();
        regPg.waitForPageLoad(1000);
        ChainTestListener.log("Check register page is visible or not");
        Assert.assertEquals(regPg.getRegistrationPageTittle(),Constants.REGISTRATION_PAGE_TITLE);
        ChainTestListener.log("Navigate back to home page");
        regPg.clickRegisterAccountLoginLink();
    }
    @Test(description = "TC05_verify navigate to forget password page from login page ")
    public void TC05_verify_navigate_to_forget_page_test() throws InterruptedException {
        ChainTestListener.log("TC04_verify navigate to forget page from login page");
        loginPg.navigateToForgetPasswordPage();
        loginPg.waitForPageLoad(1000);
        ChainTestListener.log("Navigate back to login page");
        driver.navigate().back();
    }
    @Test(description = "TC06_verify empty credentials test")
    public void TC06_verify_empty_credentials_test() throws InterruptedException {
        ChainTestListener.log("TC06_verify credentials test");
        loginPg.doLogin("","");
        loginPg.waitForPageLoad(1000);
        ChainTestListener.log("Check for empty credentials error message");
        Assert.assertTrue(loginPg.getEmptyCredentialsErrorMessage().contains(Constants.EMPTY_CREDS_ERROR_MSG));
    }
    @Test(description = "TC07_verify valid credentials test",dependsOnMethods = {"TC06_verify_empty_credentials_test()"})
    public void TC07_verify_valid_credentials_test() throws InterruptedException, IOException {
        ChainTestListener.log("TC07_verify valid credentials test");
        loginPg.doLogin(WebDriverFactory.readPropertyValue("username"),WebDriverFactory.readPropertyValue("pwd"));
        myAccPg.waitForPageLoad(1000);
        ChainTestListener.log("verify my account page tittle");
        Assert.assertEquals(myAccPg.getMyAccountPageTittle(),Constants.MYACCOUNT_PAGE_TITLE);
    }
    @Test(description = "TC08_verify logout from MyAcccount test",dependsOnMethods = {"TC07_verify_valid_credentials_test()"})
    public void TC08_verify_logout_from_myAccount_test() throws InterruptedException, IOException {
        ChainTestListener.log("TC08_verify logout from MyAcccount test");
        Assert.assertEquals(myAccPg.getMyAccountPageTittle(),Constants.MYACCOUNT_PAGE_TITLE);
        myAccPg.clickLogoutLink();
        logoutPg.waitForPageLoad(1000);
        ChainTestListener.log("verify logout page tittle");
        Assert.assertEquals(logoutPg.getLogoutPageTittle(),Constants.LOGOUT_PAGE_TITLE);
        ChainTestListener.log("click continue in logout page");
        logoutPg.clickAccountContinuebtn();
        homePg.waitForPageLoad(2000);
        Assert.assertEquals(homePg.getHomePageTittle(),Constants.HOME_PAGE_TITLE);
    }



}
