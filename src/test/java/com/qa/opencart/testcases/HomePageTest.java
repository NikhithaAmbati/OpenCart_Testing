package com.qa.opencart.testcases;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.factory.TestBase;
import com.qa.opencart.pages.HomePage;
import com.qa.opencart.pages.LoginPage;
import com.qa.opencart.pages.RegistrationPage;
import com.qa.opencart.utilities.Constants;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HomePageTest extends TestBase {

    private HomePage homePg;
    private RegistrationPage regPg;
    private LoginPage loginPg;

    @BeforeClass
    public void pageClassInstantiationSetUp(){
        homePg = new HomePage(driver);
        regPg= new RegistrationPage(driver);
        loginPg= new LoginPage(driver);
    }
    @Test(description = "TC01_verify the openCart page tittle test")
    public void TC01_verify_the_openCart_page_tittle_test(){
        ChainTestListener.log("TC01_verify the openCart page tittle test");
        Assert.assertEquals(homePg.getHomePageTittle(), Constants.HOME_PAGE_TITLE);
    }
    @Test(description = "TC02_verify the openCart page logo test")
    public void TC02_verify_the_openCart_page_logo_test(){
        ChainTestListener.log("TC02_verify the openCart page logo test");
        Assert.assertTrue(homePg.isOpenCartLogoExists(),"OpenCart logo doesn't exists");
    }
    @Test(description = "TC03_verify the openCart featured section cards count test")
    public void TC03_verify_the_openCart_featured_section_cards_count_test(){
        ChainTestListener.log("TC03_verify the openCart featured section cards count test");
        Assert.assertTrue(homePg.getFeaturedSectionCardCount()==4,"featured section count is mis-matched");
    }
    @Test(description = "TC04_verify navigate to register page from home page")
    public void TC04_verify_navigate_to_register_page_from_home_page() throws InterruptedException {
        ChainTestListener.log("TC04_verify navigate to register page from home page");
        homePg.navigateToRegisterPage();
        regPg.waitForPageLoad(1000);
        ChainTestListener.log("Check register page is visible or not");
        Assert.assertEquals(regPg.getRegistrationPageTittle(),Constants.REGISTRATION_PAGE_TITLE);
        ChainTestListener.log("Navigate back to home page");
        regPg.navigateToHomePage();
    }
    @Test(description = "TC05_verify navigate to login page from home page")
    public void TC05_verify_navigate_to_login_page_from_home_page() throws InterruptedException {
        ChainTestListener.log("TC04_verify navigate to login page from home page");
        homePg.navigateToLoginPage();
        loginPg.waitForPageLoad(1000);
        ChainTestListener.log("Check login page is visible or not");
        Assert.assertEquals(loginPg.getLoginPageTittle(),Constants.LOGIN_PAGE_TITLE);
        ChainTestListener.log("Navigate back to home page");
        loginPg.navigateToHomePage();
    }

}
