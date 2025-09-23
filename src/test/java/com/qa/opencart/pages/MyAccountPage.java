package com.qa.opencart.pages;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.utilities.Constants;
import com.qa.opencart.utilities.WebDriverUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class MyAccountPage extends WebDriverUtils {
    private Logger log = LogManager.getLogger(MyAccountPage.class);
    public MyAccountPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }
    @FindBy (xpath="//span[normalize-space()='My Account']")
    private WebElement myAccountMenu;

    @FindBy (xpath ="//input[@name='search']")
    private WebElement searchEditBox;

    @FindBy (css="button[class='btn btn-default btn-lg']")
    private WebElement searchTorchBtn;

    @FindBy (xpath = "//i[@class='fa fa-home']")
    private WebElement homeIcon;

    @FindBy (xpath = "//a[normalize-space()='Account']")
    private WebElement accountBreadCrumb;

    @FindBy(css="#content h2")
    private List<WebElement> myAccountHeaderList;

    @FindBy(xpath="//div[@id='top-links']/ul/li[2]/ul/li")
    private List<WebElement> myAccountMenuOptionList;

    @FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Logout']")
    private WebElement logoutLink;

    public String getMyAccountPageTittle(){
        return getTitle();
    }
    public String getMyAccountPageURL(){
        return waitForUrlContains(Constants.MY_ACCOUNT_PAGE_FRACTION_URL);
    }
    public boolean isSearchEditBoxExists(){
        return isDisplayed(searchEditBox);
    }
    public void clickOnSearchTorchBtn() throws InterruptedException {
        click(searchTorchBtn);
    }
    public void navigateToHomePage(){
        try{
            ChainTestListener.log("Click on HomePage Icon");
            click(homeIcon);
        } catch (NoSuchElementException | InterruptedException e) {
            ChainTestListener.log("Unable to find HomePage Icon");
        }
    }
    public void clickMyAccountMenu(){
        try{
            ChainTestListener.log("click on MyAccount menu");
            click(myAccountMenu);
        } catch (NoSuchElementException | InterruptedException e) {
            ChainTestListener.log("Unable to click on MyAccount menu");
            e.printStackTrace();
        }
    }
    public boolean isLogoutExists() throws InterruptedException {
        clickMyAccountMenu();
        return isDisplayed(logoutLink);
    }
    public void clickLogoutLink(){
        try{
            if(isLogoutExists()){
                ChainTestListener.log("click on Logout Link");
                click(logoutLink);
            }
        } catch (NoSuchElementException | InterruptedException e) {
            ChainTestListener.log("Unable to click on Logout link");
            e.printStackTrace();
        }
    }
    public List<String> getMyAccountMenuOptionList(){
        List<String>myAccountMenuOptionsTextList = new ArrayList<>();
        try{
            clickMyAccountMenu();
            for(WebElement option:myAccountMenuOptionList){
                String text = option.getText();
                myAccountMenuOptionsTextList.add(text);
            }
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return myAccountMenuOptionsTextList;
    }
    public List<String> getMyAccountHeaderOptionsList(){
        List<String>myAccountHeaderOptionsTextList = new ArrayList<>();
        try{

            for(WebElement option:myAccountHeaderList){
                String text = option.getText();
                myAccountHeaderOptionsTextList.add(text);
            }
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return myAccountHeaderOptionsTextList;
    }
    public ResultsPage doProductSearch(String productName) throws InterruptedException{
        ChainTestListener.log("searching for the product: "+productName);
        try{
            if(isSearchEditBoxExists()){
                ChainTestListener.log("type the product in search field");
                type(searchEditBox,productName);
                ChainTestListener.log("click on search torch icon");
                click(searchTorchBtn);
            }
        }catch(NoSuchElementException e){
            ChainTestListener.log("unable to search for the product: as search is not present");
        }
        return new ResultsPage(driver);
    }

    public void pressEscapeKey(){
        Actions act = new Actions(driver);
        act.sendKeys(Keys.ESCAPE).perform();
    }
    public boolean isMyAccountBreadCrumbExists(){
        return accountBreadCrumb.isDisplayed();

    }
    public boolean isLogoutLinkDisplayed() {
        try {
            return logoutLink.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }


}
