package com.cuscatlan.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(css = "input[name='email'], #field-email")
    private WebElement emailInput;

    @FindBy(css = "input[name='password'], #field-password")
    private WebElement passwordInput;

    @FindBy(css = "#submit-login, button[data-link-action='sign-in']")
    private WebElement submitLoginButton;

    @FindBy(css = ".alert-danger, .alert.alert-danger")
    private WebElement errorMessageAlert;

    @FindBy(css = "a[data-link-action='display-register-form'], .no-account a")
    private WebElement createAccountLink;

    @FindBy(css = ".user-info .logout, a[href*='mylogout']")
    private WebElement signOutButton;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean areLoginFieldsDisplayed() {
        return isDisplayed(emailInput) && isDisplayed(passwordInput);
    }

    public void enterEmail(String email) {
        type(emailInput, email);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    public void clickSubmitLogin() {
        click(submitLoginButton);
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickSubmitLogin();
    }

    public String getErrorMessage() {
        return getText(errorMessageAlert);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessageAlert);
    }

    public boolean isLoggedInSuccessfully() {
        try {
            return isDisplayed(signOutButton) || driver.getCurrentUrl().contains("my-account");
        } catch (Exception e) {
            return false;
        }
    }
}
