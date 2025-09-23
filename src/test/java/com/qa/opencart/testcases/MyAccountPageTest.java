package com.qa.opencart.testcases;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.factory.TestBase;
import com.qa.opencart.factory.WebDriverFactory;
import com.qa.opencart.pages.*;
import com.qa.opencart.utilities.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;
import java.io.IOException;

public class MyAccountPageTest extends TestBase{
    private HomePage homePg;
    private RegistrationPage regPg;
    private LoginPage loginPg;
    private MyAccountPage myAccPg;
    private ResultsPage resultsPg;
    private LogoutPage logoutPg;

    @BeforeClass
    public void pageClassInstantiationSetUp() throws InterruptedException, IOException{
        homePg = new HomePage(driver);
        regPg = new RegistrationPage(driver);
        loginPg = new LoginPage(driver);
        myAccPg = new MyAccountPage(driver);
        resultsPg = new ResultsPage(driver);
        logoutPg = new LogoutPage(driver);
        ChainTestListener.log("navigate to login page");
        homePg.navigateToLoginPage();
        loginPg.doLogin(WebDriverFactory.readPropertyValue("username"),WebDriverFactory.readPropertyValue("pwd"));
        myAccPg.waitForPageLoad(1000);
        ChainTestListener.log("verify my account page title");
        Assert.assertEquals(myAccPg.getMyAccountPageTittle(),Constants.MYACCOUNT_PAGE_TITLE);
    }
    @Test(description="TC01_Verify the my account page tittle test")
    public void TC01_Verify_myAccount_page_tittle_Test(){
        ChainTestListener.log("TC01_Verify_myAccount_page_tittle_Test()");
        Assert.assertEquals(myAccPg.getMyAccountPageTittle(),Constants.MYACCOUNT_PAGE_TITLE);
    }

    @Test(description="TC02_Verify the my account page url test",dependsOnMethods = {"TC01_Verify_myAccount_page_tittle_Test"})
    public void TC02_Verify_myAccount_page_url_Test(){
        ChainTestListener.log("TC02_Verify_myAccount_page_url_Test()");
        Assert.assertTrue(myAccPg.getMyAccountPageURL().contains(Constants.MY_ACCOUNT_PAGE_FRACTION_URL));
    }
    @Test(description="TC03_Verify MyAccount page elements test",dependsOnMethods = {"TC02_Verify_myAccount_page_url_Test"})
    public void TC03_Verify_myAccount_page_elements_Test() throws InterruptedException{
        ChainTestListener.log("TC03_Verify_myAccount_page_elements_Test");
        Assert.assertTrue(myAccPg.isMyAccountBreadCrumbExists(),"MyAccount bread crumb exists");
        Assert.assertTrue(myAccPg.isLogoutExists(),"Logout exists under my account menu");
        myAccPg.pressEscapeKey();
    }

    @Test(description="TC04_Verify myAccount menu options presence test",dependsOnMethods = {"TC03_Verify_myAccount_page_elements_Test"})
    public void TC04_Verify_myAccount_menu_options_Test() throws InterruptedException{
        ChainTestListener.log("TC04_Verify myAccount menu options presence test ");
        ChainTestListener.log("Verify the my account menu options");
        Assert.assertEquals(myAccPg.getMyAccountMenuOptionList(),Constants.EXPECTED_MYACCOUNT_MENU_OPTIONS_LIST);
        myAccPg.pressEscapeKey();
    }
    @Test(description="TC05_Verify myAccount header options list test",dependsOnMethods = {"TC04_Verify_myAccount_menu_options_Test"})
    public void TC05_Verify_myAccount_header_options_Test() throws InterruptedException{
        ChainTestListener.log("TC05_Verify myAccount header options list test()");
        ChainTestListener.log("Verify the my account header options");
        Assert.assertEquals(myAccPg.getMyAccountHeaderOptionsList(),Constants.EXPECTED_MYACCOUNT_HEADER_OPTIONS_LIST);
    }
    @Test(description="TC06_Verify broken_links test",dependsOnMethods = {"TC05_Verify_myAccount_header_options_Test"})
    public void TC06_Verify_broken_links_Test() throws InterruptedException, IOException{
        ChainTestListener.log("TC06_Verify_broken_links_Test()");
        ChainTestListener.log("fetch all the links from my account page");
        List<WebElement>myAccountPageLinksList = driver.findElements(By.tagName("a"));
        for(WebElement link:myAccountPageLinksList){
            verifyUrls(link.getDomAttribute("href"));
        }
        myAccPg.pressEscapeKey();
    }

    @Test(description="TC07_Verify product search test",dataProvider="productTestData")
    public void TC07Verify_product_Search_Test(String productName) throws InterruptedException, IOException{
        ChainTestListener.log("TC07_Verify_product_Search_Test()");
        resultsPg = myAccPg.doProductSearch(productName);
        resultsPg.waitForPageLoad(1000);
        SoftAssert sa = new SoftAssert();
        ChainTestListener.log("verify results page title");
        sa.assertEquals(resultsPg.getTitle(),"Search - "+productName);
        sa.assertTrue(resultsPg.getProductListSize()>0);
        ChainTestListener.log("navigate back to my account page");
        resultsPg.navigateToMyAccountPage();
        myAccPg.waitForPageLoad(2000);
        sa.assertAll();
    }
    @DataProvider
    public Object[][] productTestData(){
        return  new Object[][]{
                {"MacBook"},
                {"Apple Cinema 30\""},
                {"Samsung"}
        };
    }


    @Test(description="TC08_Verify logout from myAccount test",dependsOnMethods={"TC07Verify_product_Search_Test"})
    public void TC08_Verify_logout_Test() throws InterruptedException, IOException{
        ChainTestListener.log("TC08_Verify_logout_Test()");
        myAccPg.clickLogoutLink();
        logoutPg.waitForPageLoad(2000);
        ChainTestListener.log(" verify logout page title");
        Assert.assertEquals(logoutPg.getTitle(),Constants.LOGOUT_PAGE_TITLE);
        ChainTestListener.log(" click continue in logout page");
        logoutPg.clickAccountContinuebtn();
        homePg.waitForPageLoad(2000);
        Assert.assertEquals(homePg.getHomePageTittle(),Constants.HOME_PAGE_TITLE);
    }

}