package com.qa.opencart.pages;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.utilities.TimeUtils;
import com.qa.opencart.utilities.WebDriverUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;
import java.util.NoSuchElementException;

public class ResultsPage extends WebDriverUtils {
    private Logger log = LogManager.getLogger(ResultsPage.class);
    public ResultsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }
    @FindBy (css="div[id='content'] h1")
    private WebElement searchResultHeader;

    @FindBy (xpath ="//a[normalize-space()='Search'] ")
    private WebElement searchResultBreadCrumb;

    @FindBy (xpath = "//i[@class='fa fa-home']")
    private WebElement homeIcon;

    @FindBy (css = "div[class*='product-layout product-grid']")
    private List<WebElement> searchProductList;

    @FindBy(css="a[title='My Account'] span[class='hidden-xs hidden-sm hidden-md']")
    private WebElement myAccountMenu;

    @FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='My Account']")
    private WebElement myAccountMenuOption;

    public String getMyAccountPageTittle(){
        return getTitle();
    }
    public boolean isSearchResultsHeaderExists(){
        return isDisplayed(searchResultHeader);
    }
    public void navigateToMyAccountPage(){
        try{
            ChainTestListener.log("Click on MyAccountPage");
            click(myAccountMenu);
            ChainTestListener.log("Click on MyAccountOptionMenu ");
            click(myAccountMenuOption);
        } catch (NoSuchElementException | InterruptedException e) {
            ChainTestListener.log("Unable to find MyAccountPage");
        }
    }
    public void selectProduct(String productName) throws InterruptedException {
        try {
            ChainTestListener.log("selecting the desired product from results:" + productName);
            click(getElement(By.linkText(productName)));
            TimeUtils.smallWait();
        } catch (NoSuchElementException ex) {
            ChainTestListener.log("unable to select the products");
        }
    }
    public int getProductListSize() throws InterruptedException{
        ChainTestListener.log("fetch the total products count in search results page");
        return searchProductList.size();
    }
    public void navigateToHomePage() throws InterruptedException{
        try{
            ChainTestListener.log("navigate to home page");
            click(homeIcon);
            TimeUtils.smallWait();
        }catch(NoSuchElementException ex){
            ChainTestListener.log("unable to find home page icon");
        }

    }

 
}
