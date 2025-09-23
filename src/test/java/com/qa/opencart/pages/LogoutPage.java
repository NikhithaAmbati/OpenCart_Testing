package com.qa.opencart.pages;

import com.qa.opencart.utilities.Constants;
import com.qa.opencart.utilities.WebDriverUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage extends WebDriverUtils {
    private Logger log = LogManager.getLogger(LogoutPage.class);
    public LogoutPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }
    @FindBy (xpath="//h1[normalize-space()='Account Logout']")
    private WebElement accountLogoutHeader;

    @FindBy (xpath ="//a[@class='btn btn-primary']")
    private WebElement accountLogoutContinuebtn;

    @FindBy (xpath="//ul[@class='breadcrumb']//a[normalize-space()='Logout']")
    private WebElement logoutBreadCrumb;

    @FindBy (css = "#content p")
    private WebElement accountLoggedoffMsg;

    @FindBy (css = "i[class='fa fa-home']")
    private WebElement homeIcon;

    public String getLogoutPageTittle(){
        return getTitle();
    }
    public String getLogoutPageURL(){
        return waitForUrlContains(Constants.LOGOUT_PAGE_FRACTION_URL);
    }
    public boolean isLogoutBreadCrumbExits(){
        return isDisplayed(logoutBreadCrumb);
    }
    public boolean isAccountLogoutHeaderExists(){
        return isDisplayed(accountLogoutHeader);
    }
    public void clickAccountContinuebtn() throws InterruptedException {
        click(accountLogoutContinuebtn);
    }

    public void navigateToHomePage() throws InterruptedException {
        click(homeIcon);
    }
    public String getAccountLoggedoffMsg(){
        return accountLoggedoffMsg.getText();
    }
}
