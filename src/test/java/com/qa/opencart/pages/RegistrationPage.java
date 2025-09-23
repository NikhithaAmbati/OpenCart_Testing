package com.qa.opencart.pages;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.utilities.Constants;
import com.qa.opencart.utilities.WebDriverUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage extends WebDriverUtils {
    private Logger log = LogManager.getLogger(RegistrationPage.class);
    public RegistrationPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }
    @FindBy (css="div[id='content'] h1")
    private WebElement registerAccountHeader;

    @FindBy (css ="div[id='content'] p a")
    private WebElement registerAccountLoginLink;

    @FindBy (css="fieldset[id='account'] legend")
    private WebElement personalDetailsLegend;

    @FindBy (xpath = "//input[@id='input-firstname']")
    private WebElement firstNameEditBox;

    @FindBy (css = "input[id='input-lastname']")
    private WebElement lastNameEditBox;

    @FindBy(name="email")
    private WebElement emailAddressEditBox;

    @FindBy(id="input-telephone")
    private WebElement telephoneEditBox;

    @FindBy(xpath = "//legend[normalize-space()='Your Password']")
    private WebElement yourPasswordLegend;

    @FindBy(id = "input-password")
    private WebElement passwordEditBox;

    @FindBy(id = "input-confirm")
    private WebElement confirmPasswordEditBox;

    @FindBy(css="input[value='1'][name='newsletter']")
    private WebElement subscribeYesRadioBtn;

    @FindBy(css="input[value='0'][name='newsletter']")
    private WebElement subscribeNoRadioBtn;

    @FindBy(css="input[value='1'][type='checkbox']")
    private WebElement privacyPolicyCheckBox;

    @FindBy(css="input[type='submit']")
    private WebElement continueBtn;

    @FindBy(xpath="//i[@class='fa fa-home']")
    private WebElement homeIcon;

    @FindBy(css=".alert.alert-danger.alert-dismissible")
    private WebElement agreeErrorMsg;

    @FindBy(xpath="(//a[normalize-space()='Register'])[2]")
    private WebElement registerBreadCrumb;

    @FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
    private WebElement emailExistsErrorMsg;

    @FindBy(xpath="//h1[contains(normalize-space(),'Your Account Has Been Created')]")
    private WebElement accountCreatedHeader;

    @FindBy(xpath="//p[contains(normalize-space(),'Congratulations! Your new account has been successfully created')]")
    private WebElement accountCreatedSuccessMsg;

    @FindBy(xpath="//a[normalize-space()='Success']")
    private WebElement accountCreatedSuccessBreadCrumbLink;

    @FindBy(xpath="//*[@id=\"content\"]/div/div/a")
    private WebElement accountCreatedContinueBtn;

    @FindBy(xpath="//a[normalize-space()='contact us']")
    private WebElement contactUsLink;

    public String getRegistrationPageTittle(){
        return getTitle();
    }
    public boolean isRegisterAccountHeaderExits(){
        return isDisplayed(registerAccountHeader);
    }
    public void clickRegisterAccountLoginLink() throws InterruptedException {
        click(registerAccountLoginLink);
    }
    public void navigateToHomePage() throws InterruptedException {
        click(homeIcon);
    }
    public boolean isPersonalDetailsLegendExists(){
        return isDisplayed(personalDetailsLegend);
    }
    public String getFirstNameEditBox() throws InterruptedException {
        return getElementAttributeValue(firstNameEditBox,"value");
    }

    public void setFirstNameEditBox(String firstName) throws InterruptedException {
        type(firstNameEditBox,firstName);
    }

    public String getLastNameEditBox() throws InterruptedException {
        return getElementAttributeValue(lastNameEditBox,"value");
    }

    public void setLastNameEditBox(String lastName) throws InterruptedException {
        type(lastNameEditBox,lastName);
    }

    public String getEmailAddressEditBox() throws InterruptedException {
        return getElementAttributeValue(emailAddressEditBox,"value");
    }

    public void setEmailAddressEditBox(String emailAddress) throws InterruptedException {
        type(emailAddressEditBox,emailAddress);
    }

    public String getTelephoneEditBox() throws InterruptedException {
        return getElementAttributeValue(telephoneEditBox,"value");
    }

    public void setTelephoneEditBox(String telephone) throws InterruptedException {
        type(telephoneEditBox,telephone);
    }

    public String getPasswordEditBox() throws InterruptedException {
        return getElementAttributeValue(passwordEditBox,"value");
    }

    public void setPasswordEditBox(String password) throws InterruptedException {
        type(passwordEditBox,password);
    }

    public String getConfirmPasswordEditBox() throws InterruptedException {
        return getElementAttributeValue(confirmPasswordEditBox,"value");
    }

    public void setConfirmPasswordEditBox(String confirmPassword) throws InterruptedException {
        type(confirmPasswordEditBox,confirmPassword);
    }
    public void setPersonalDetails(String fName,String lName,String mail,String phone) throws InterruptedException {
        setFirstNameEditBox(fName);
        setLastNameEditBox(lName);
        setEmailAddressEditBox(mail);
        setTelephoneEditBox(phone);
    }
    public void setPassword(String pwd, String confirmPwd) throws InterruptedException {
        setPasswordEditBox(pwd);
        setConfirmPasswordEditBox(confirmPwd);
    }
    public void clickOnContinueBtn(){
        try{
            ChainTestListener.log("Click on continue btn");
            if(continueBtn.isDisplayed()&&continueBtn.isEnabled()){
                click(continueBtn);
            }
        }
        catch(NoSuchElementException e){
            ChainTestListener.log("Element not found"+e.getMessage());
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    public void checkAgreeCheckBox(){
        try{
            ChainTestListener.log("Click on check agree checkbox");
            if(!privacyPolicyCheckBox.isSelected()){
                click(privacyPolicyCheckBox);
            }
        }
        catch(NoSuchElementException e){
            ChainTestListener.log("Element not found"+e.getMessage());
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    public void selectSubscribe(String option) {
        try{
            ChainTestListener.log("Select NewsLetter subscription yes or no");
            if(option.equalsIgnoreCase("yes")){
                ChainTestListener.log("select yes radio button");
                click(subscribeYesRadioBtn);
            }
            else{
                ChainTestListener.log("select no radio button");
                click(subscribeNoRadioBtn);
            }
        }
        catch (NoSuchElementException | InterruptedException e){
            ChainTestListener.log("Element not found"+e.getMessage());

        }
    }
    public void clickOnContactUsLink() throws InterruptedException {
        ChainTestListener.log("click on contact us link");
        click(contactUsLink);
    }
    public void clickOnAccountHasBeenCreatedContinueBtn() throws InterruptedException{
        try{
            ChainTestListener.log("click on accountCreatedContinueBtn");
            click(accountCreatedContinueBtn);
        }catch(NoSuchElementException ex){
            ChainTestListener.log("unable to perform click action on AccountCreatedContinueBtn");
            ex.printStackTrace();
        }
    }
    public WebElement getAccountCreatedHeaderElement() throws InterruptedException{
        return accountCreatedHeader;
    }
    public String getAccountCreatedHeader() throws InterruptedException{
        return getText(accountCreatedHeader);
    }

    public String getAccountCreatedSuccessMsg() throws InterruptedException{
        return getText(accountCreatedSuccessMsg);
    }

    public WebElement getAccountCreatedBreadCrumbSuccessLink(){
        return accountCreatedSuccessBreadCrumbLink;
    }

    public WebElement getAccountCreatedSuccMsg(){

        return accountCreatedSuccessMsg;
    }

    public boolean isAccountCreatedSuccMsgExist(){

        return isDisplayed(accountCreatedSuccessMsg);
    }

    public boolean isAccountCreatedBreadCrumbSuccLinkExist(){
        return isDisplayed(accountCreatedSuccessBreadCrumbLink);
    }

}
