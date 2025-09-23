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
import java.util.Map;

public class ProductDetailsPageTest extends TestBase{
    private HomePage homePg;
    private RegistrationPage regPg;
    private LoginPage loginPg;
    private MyAccountPage myAccPg;
    private ResultsPage resultsPg;
    private ProductDetailsPage productDetailsPg;
    private LogoutPage logoutPg;

    @BeforeClass
    public void pageClassInstantiationSetUp() throws InterruptedException, IOException{
        homePg = new HomePage(driver);
        regPg = new RegistrationPage(driver);
        loginPg = new LoginPage(driver);
        myAccPg = new MyAccountPage(driver);
        resultsPg = new ResultsPage(driver);
        productDetailsPg= new ProductDetailsPage(driver);
        logoutPg = new LogoutPage(driver);
        ChainTestListener.log("navigate to login page");
        homePg.navigateToLoginPage();
        loginPg.doLogin(WebDriverFactory.readPropertyValue("username"),WebDriverFactory.readPropertyValue("pwd"));
        myAccPg.waitForPageLoad(1000);
        ChainTestListener.log("verify my account page title");
        Assert.assertEquals(myAccPg.getMyAccountPageTittle(),Constants.MYACCOUNT_PAGE_TITLE);
    }
    @Test(description="TC01_Verify product image test", dataProvider = "productImage", priority=1)
    public void TC01_Verify_product_image_Test(String searchKeyword,String productName, int imgCount) throws InterruptedException {
        ChainTestListener.log("TC01_Verify product image test()- running for "+ searchKeyword);
        resultsPg = myAccPg.doProductSearch(searchKeyword);
        resultsPg.waitForPageLoad(2000);
        ChainTestListener.log("verify results page tittle");
        SoftAssert sa= new SoftAssert();
        sa.assertEquals(resultsPg.getTitle(), "Search - " + searchKeyword);
        sa.assertTrue(resultsPg.getProductListSize() > 0, "Product list should not be empty");
        ChainTestListener.log("Select the product");
        resultsPg.selectProduct(productName);
        ChainTestListener.log("verify product details page");
        sa.assertEquals(productDetailsPg.getProductName(), productName);
        int actualImgCount = productDetailsPg.getProductImgCount();
        ChainTestListener.log("Comparing actual image count and expected img count");
        sa.assertEquals(actualImgCount, imgCount, "Image count mismatch");
        ChainTestListener.log("Navigate back to MyAccount page");
        resultsPg.navigateToMyAccountPage();
        myAccPg.waitForPageLoad(2000);

        sa.assertAll();
    }

    @DataProvider(name="productImage")
    public Object[][] productImageTestData(){
        return new Object[][]{
                {"MacBook", "MacBook", 5},
                {"Apple", "Apple Cinema 30\"", 6},
                {"Samsung", "Samsung SyncMaster 941BW", 1}
        };
    }

    @Test(description="TC02_Verify the product meta data",priority = 2)
    public void TC02_Verify_the_product_meta_data_Test() throws InterruptedException {
        ChainTestListener.log("TC02_Verify the product meta data");
        String productName= "MacBook";
        resultsPg = myAccPg.doProductSearch(productName);
        resultsPg.waitForPageLoad(1000);
        ChainTestListener.log("verify results page tittle");
        SoftAssert sa= new SoftAssert();
        sa.assertEquals(resultsPg.getTitle(),"Search - "+productName);
        sa.assertTrue(resultsPg.getProductListSize()>0);
        ChainTestListener.log("select the product");
        resultsPg.selectProduct(productName);
        ChainTestListener.log("verify the product details page");
        sa.assertEquals(productDetailsPg.getTitle(),productName);
        Map<String,String> actualProductInfoMap =  productDetailsPg.getProductInformation();
        sa.assertEquals(actualProductInfoMap.get("Brand"),"Apple");
        sa.assertEquals(actualProductInfoMap.get("Product Code"),"Product 16");
        sa.assertEquals(actualProductInfoMap.get("Reward Points"),"600");
        sa.assertEquals(actualProductInfoMap.get("Availability"),"Out Of Stock");
        sa.assertEquals(actualProductInfoMap.get("actualPrice"),"$602.00");
        sa.assertAll();
    }
    @Test(description="TC03_Verify AddToCart test",priority = 3)
    public void TC03_Verify_Add_To_Cart_Test() throws InterruptedException{
        ChainTestListener.log("TC03_Verify AddToCart test");
        ChainTestListener.log("enter quantity");
        productDetailsPg.setQuantity("2");
        ChainTestListener.log("Click on Add To Cart button");
        productDetailsPg.clickOnAddCartBtn();
        Assert.assertTrue(productDetailsPg.getAddToCartSuccessMessage().contains("Success: You have added MacBook to your shopping cart!"));
        ChainTestListener.log("Click on Shopping cart link");
        productDetailsPg.navigateToShoppingCartPage();
    }
    @Test(description="TC04_Verify logout from myAccount test",dependsOnMethods={"TC03_Verify_Add_To_Cart_Test"})
    public void TC04_Verify_logout_Test() throws InterruptedException, IOException{
        ChainTestListener.log("TC05_Verify_logout_Test()");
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