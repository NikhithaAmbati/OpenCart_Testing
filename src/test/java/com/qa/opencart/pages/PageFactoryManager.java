package com.qa.opencart.pages;

import org.openqa.selenium.WebDriver;

public class PageFactoryManager {
    private WebDriver driver;

    public PageFactoryManager(WebDriver driver){
        this.driver= driver;
    }

    public LoginPage getLoginPage(){
        return new LoginPage(driver);
    }
    public LogoutPage getLogoutPage(){
        return new LogoutPage(driver);
    }
    public MyAccountPage getMyAccountPage(){
        return new MyAccountPage(driver);
    }
    public ProductDetailsPage getProductDetailsPage(){
        return new ProductDetailsPage(driver);
    }
    public RegistrationPage getRegistrationPage(){
        return new RegistrationPage(driver);
    }
    public ResultsPage getResultsPage(){
        return new ResultsPage(driver);
    }
}
