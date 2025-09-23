package com.qa.opencart.pages;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.utilities.Constants;
import com.qa.opencart.utilities.TimeUtils;
import com.qa.opencart.utilities.WebDriverUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductDetailsPage extends WebDriverUtils {
    private Logger log = LogManager.getLogger(ProductDetailsPage.class);
    public ProductDetailsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }
    @FindBy(css = "div#content h1")
    private WebElement productHeader;

    @FindBy (css ="a.thumbnail img")
    private List<WebElement> productImageList;

    @FindBy (xpath="(//div[@id='content']/div/div[2]/ul[@class='list-unstyled'])[position()=1]/li")
    private List<WebElement> productMetaDataList;

    @FindBy (css = "input[id='input-quantity']")
    private WebElement quantityEditBox;

    @FindBy(xpath = "//div[@id='account-login']//li[1]")
    private WebElement homeIcon;

    @FindBy(xpath = "(//div[@id='content']/div/div[2]/ul[@class='list-unstyled'])[position()=2]/li")
    private List<WebElement> productPriceList;

    @FindBy(css="button[id='button-cart']")
    private WebElement addToCartBtn;

    @FindBy(css= ".alert.alert-success.alert-dismissible")
    private WebElement prodAddedtoCartSuccMsg;

    @FindBy (xpath="//a[normalize-space()='shopping cart']")
    private WebElement shoppingCartLink;

    public String getProductsDetailsPageTittle(){
        return getTitle();
    }
    public String getProductName() throws InterruptedException {
        return getText(productHeader);
    }
    public String getAddToCartSuccessMessage() throws InterruptedException {
        return getText(prodAddedtoCartSuccMsg);
    }
    public int getProductImgCount() throws InterruptedException{
        return productImageList.size();
    }
    public void navigateToShoppingCartPage() throws InterruptedException {
        try{
            ChainTestListener.log("Navigating to shopping cart page");
            click(shoppingCartLink);
        } catch (Exception e) {
            ChainTestListener.log("Unable to navigate to shopping cart page");
        }

    }
    public void clickOnAddCartBtn() throws InterruptedException {
        ChainTestListener.log("Click on add to cart button");
        click(addToCartBtn);
        waitForElementVisible(By.cssSelector(".alert.alert-success.alert-dismissible"));
       // waitForElementVisible(prodAddedtoCartSuccMsg, 10); // wait until success msg is visible
    }
    public void setQuantity(String Quantity) throws InterruptedException {
        ChainTestListener.log("Entering the product quantity in quantity edit box");
        type(quantityEditBox,Quantity);
    }
    public void navigateToHomePage() throws InterruptedException {
        try{
            ChainTestListener.log("Redirect to home page");
            click(homeIcon);
        }
        catch (Exception e){
            ChainTestListener.log("unable to redirect to home page");
        }

    }
    private Map<String,String> productMap;
    public void getProductMetaData(){
        ChainTestListener.log("Fetching Product meta data");
        ChainTestListener.log("Product meta data count is:"+productMetaDataList.size());
        for(WebElement pmd:productMetaDataList){
            String metaText= pmd.getText();
            ChainTestListener.log("Split metaText based on :");
            String[] metadataArray= metaText.split(":");
            ChainTestListener.log("fetch meta key and meta value");
            String metaKey= metadataArray[0].trim();
            String metaValue= metadataArray[1].trim();
            ChainTestListener.log("Insert meta key and meta value into map");
            productMap.put(metaKey,metaValue);

        }
    }
    public void getProductPriceData(){
        ChainTestListener.log("Product meta price count is:"+productPriceList.size());
        String price =productPriceList.get(0).getText().trim();
        String extraTaxPrice =productPriceList.get(1).getText().trim();
        ChainTestListener.log("Store the price value in the map");
        productMap.put("actualPrice",price);
        productMap.put("actualTaxPrice",extraTaxPrice);
    }
    public Map<String,String> getProductInformation(){
        productMap= new HashMap<>();
        getProductMetaData();
        getProductPriceData();
        return productMap;
    }
}
