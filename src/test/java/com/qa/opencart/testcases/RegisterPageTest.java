 package com.qa.opencart.testcases;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.github.javafaker.Faker;
import com.qa.opencart.factory.TestBase;
import com.qa.opencart.factory.WebDriverFactory;
import com.qa.opencart.pages.*;
import com.qa.opencart.utilities.Constants;
import com.qa.opencart.utilities.ExcelUtils;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.util.Locale;
import java.util.Map;

public class RegisterPageTest extends TestBase{
    String fName,lName,email,telephone;
    @BeforeTest
    public void testDataSetup(){
        ChainTestListener.log("Generating fake test data using java faker class");
        Faker fkObj= new Faker(new Locale("en-us"));
        fName=fkObj.address().firstName();
        lName=fkObj.address().lastName();
        email=fkObj.internet().emailAddress();
        telephone=fkObj.phoneNumber().phoneNumber();
    }
    private HomePage homePg;
    private RegistrationPage regPg;
    private MyAccountPage myAccPg;
    private LogoutPage logoutPg;

    @BeforeClass
    public void pageClassInstantiationSetUp() throws InterruptedException, IOException{
        homePg = new HomePage(driver);
        regPg = new RegistrationPage(driver);
        myAccPg = new MyAccountPage(driver);
        logoutPg = new LogoutPage(driver);
    }
    @BeforeMethod
    public void navigateToRegisterPage() throws InterruptedException {
        ChainTestListener.log("navigate to Register page");
        homePg.navigateToRegisterPage();
        myAccPg.waitForPageLoad(2000);
        ChainTestListener.log("Verify register page tittle");
        Assert.assertEquals(regPg.getRegistrationPageTittle(),Constants.REGISTRATION_PAGE_TITLE);

    }
    @Test(description="TC01_Register an account with faker test data ")
    public void TC01_Register_an_account_with_faker_test_data() throws InterruptedException {
        ChainTestListener.log("TC01_Register an account with faker test data");
        try{
            ChainTestListener.log("Enter personal details");
            regPg.setPersonalDetails(fName,lName,email,telephone);
            ChainTestListener.log("Set the password");
            String pwd= WebDriverFactory.randomAlphaNumeric();
            regPg.setPasswordEditBox(pwd);
            ChainTestListener.log("Set confirm password");
            regPg.setConfirmPasswordEditBox(pwd);
            ChainTestListener.log("NewsLetter radio button");
            regPg.selectSubscribe("yes");
            ChainTestListener.log("Select the agree check box");
            regPg.checkAgreeCheckBox();
            ChainTestListener.log("Click on continue button ");
            regPg.clickOnContinueBtn();
            ChainTestListener.log("Verify the account creation Success message and header text");
            wait.until(ExpectedConditions.visibilityOf(regPg.getAccountCreatedHeaderElement()));
            wait.until(ExpectedConditions.visibilityOf(regPg.getAccountCreatedSuccMsg()));
            wait.until(ExpectedConditions.visibilityOf(regPg.getAccountCreatedBreadCrumbSuccessLink()));
            Assert.assertEquals(regPg.getAccountCreatedHeader(),Constants.YOUR_ACCNT_CREATED_HEADER);
            Assert.assertEquals(regPg.getAccountCreatedSuccessMsg(), Constants.YOUR_ACCNT_CREATED_SUCC_MSG,
                    "Account creation success message did not match!");
            ChainTestListener.log("Click on Continue button in account created success page");
            regPg.clickOnAccountHasBeenCreatedContinueBtn();
            ChainTestListener.log("wait for account creation page");
            myAccPg.waitForPageLoad(2000);
            Assert.assertTrue(myAccPg.getMyAccountPageURL().contains(Constants.MY_ACCOUNT_PAGE_FRACTION_URL),
                    "My Account page URL did not contain expected value!");

        } catch (Exception e) {
            ChainTestListener.log("Account creation failed");
        }

    }

    @DataProvider(name = "excelData")
    public Object[][] excelTestData() throws IOException, org.apache.poi.openxml4j.exceptions.InvalidFormatException {
        String path = System.getProperty("user.dir") + Constants.TEST_DATA_FILE_PATH;
        return new ExcelUtils().getTestData(path, Constants.REGISTER_SHEET_NAME);
    }

    @Test(description="TC02_Register an account with Excel sheet data",dataProvider = "excelData")
    public void TC02_Register_an_account_with_Excel_sheet_data(String fName,String lName,String telephone,String pwd,String subscribe) throws InterruptedException {
        ChainTestListener.log("TC02_Register an account with Excel sheet data");
        try{
            ChainTestListener.log("Enter the personal details");
            String randomEmail = WebDriverFactory.randomAlphaNumeric() + "@test.com";
            regPg.setPersonalDetails(fName,lName,randomEmail,telephone);
            ChainTestListener.log("Set password and confirm password");
            regPg.setPasswordEditBox(pwd);
            regPg.setConfirmPasswordEditBox(pwd);
            ChainTestListener.log("NewsLetter radio button");
            regPg.selectSubscribe(subscribe);
            ChainTestListener.log("Select the agree check box");
            regPg.checkAgreeCheckBox();
            ChainTestListener.log("Click on continue button ");
            regPg.clickOnContinueBtn();
            ChainTestListener.log("Verify the account creation Success message and header text");
            wait.until(ExpectedConditions.visibilityOf(regPg.getAccountCreatedHeaderElement()));
            wait.until(ExpectedConditions.visibilityOf(regPg.getAccountCreatedSuccMsg()));
            wait.until(ExpectedConditions.visibilityOf(regPg.getAccountCreatedBreadCrumbSuccessLink()));
            Assert.assertEquals(regPg.getAccountCreatedHeader(),Constants.YOUR_ACCNT_CREATED_HEADER);
            Assert.assertEquals(regPg.getAccountCreatedSuccessMsg(), Constants.YOUR_ACCNT_CREATED_SUCC_MSG,
                    "Account creation success message did not match!");
            ChainTestListener.log("Click on Continue button in account created success page");
            regPg.clickOnAccountHasBeenCreatedContinueBtn();
            ChainTestListener.log("wait for account creation page");
            myAccPg.waitForPageLoad(2000);
            Assert.assertEquals(myAccPg.getMyAccountPageURL(),Constants.MY_ACCOUNT_PAGE_FRACTION_URL);


        } catch (Exception e) {
            ChainTestListener.log("Account creation failed");
        }

    }
    @AfterMethod
    public void Verify_logout_Test() throws InterruptedException, IOException {
        ChainTestListener.log("TC03_Verify_logout_Test()");
        try {
            if (myAccPg.isLogoutLinkDisplayed()) {
                myAccPg.clickLogoutLink();
                logoutPg.waitForPageLoad(2000);
                Assert.assertEquals(logoutPg.getTitle(), Constants.LOGOUT_PAGE_TITLE);
                logoutPg.clickAccountContinuebtn();
                homePg.waitForPageLoad(2000);
                Assert.assertEquals(homePg.getHomePageTittle(), Constants.HOME_PAGE_TITLE);
            } else {
                ChainTestListener.log("Logout link not displayed, skipping logout test");
            }
        } catch (Exception e) {
            ChainTestListener.log("Logout failed: " + e.getMessage());
        }
    }
}