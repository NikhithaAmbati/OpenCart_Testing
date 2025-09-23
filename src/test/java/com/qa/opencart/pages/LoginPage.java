package com.qa.opencart.pages;

import com.qa.opencart.utilities.Constants;
import com.qa.opencart.utilities.WebDriverUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class LoginPage extends WebDriverUtils {
    private Logger log = LogManager.getLogger(LoginPage.class);
    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }
    @FindBy (xpath="//h2[normalize-space()='New Customer']")
    private WebElement newCustomerHeader;

    @FindBy (xpath ="//a[normalize-space()='Continue']")
    private WebElement newCustomerContinuebtn;

    @FindBy (xpath="//h2[normalize-space()='Returning Customer']")
    private WebElement returningCustomerHeader;

    @FindBy (xpath = "//input[@id='input-email']")
    private WebElement emailAddressEditBox;

    @FindBy (css = "input[id='input-password']")
    private WebElement passwordEditBox;

    @FindBy(xpath="(//a[normalize-space()='Forgotten Password'])[1]")
    private WebElement forgetPasswordLink;

    @FindBy(xpath="//input[@value='Login']")
    private WebElement loginBtn;

    @FindBy(xpath = "//div[@id='account-login']//li[1]")
    private WebElement homeIcon;

    @FindBy(xpath = "(//a[normalize-space()='Login'])[2]")
    private WebElement loginBreadCrumb;

    @FindBy(css="div[class='alert alert-danger alert-dismissible']")
    private WebElement emptyCredErrorMessage;

    public String getLoginPageTittle(){
        return getTitle();
    }
    public String getLoginPageURL(){
        return waitForUrlContains(Constants.LOGIN_PAGE_FRACTION_URL);
    }
    public boolean isLoginBreadCrumbExits(){
        return isDisplayed(loginBreadCrumb);
    }
    public boolean isNewCustomerHeaderExists(){
        return isDisplayed(newCustomerHeader);
    }
    public void clickNewCustomerContinuebtn() throws InterruptedException {
        click(newCustomerContinuebtn);
    }
    public boolean isReturningCustomerHeaderExits(){
        return isDisplayed(returningCustomerHeader);
    }
    public void navigateToForgetPasswordPage() throws InterruptedException {
        click(forgetPasswordLink);
    }
    public void doLogin(String userName, String pwd) throws InterruptedException {
        type(emailAddressEditBox,userName);
        type(passwordEditBox, pwd);
        click(loginBtn);
    }
    public void navigateToHomePage() throws InterruptedException {
        click(homeIcon);
    }
    public String getEmptyCredentialsErrorMessage(){
        return emptyCredErrorMessage.getText();
    }
}
