package com.cuscatlan.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ContactUsPage extends BasePage {

    @FindBy(css = "#main h1, .contact-form h1, h1")
    private WebElement pageTitle;

    @FindBy(css = "select[name='id_contact']")
    private WebElement subjectDropdown;

    @FindBy(css = "input[name='from']")
    private WebElement emailInput;

    @FindBy(css = "textarea[name='message']")
    private WebElement messageArea;

    @FindBy(css = "input[name='submitMessage']")
    private WebElement sendButton;

    @FindBy(css = ".alert-danger, .alert.alert-danger")
    private WebElement errorMessageAlert;

    @FindBy(css = ".alert-success, .alert.alert-success")
    private WebElement successMessageAlert;

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isContactUsPageDisplayed() {
        try {
            return isDisplayed(pageTitle) || driver.getCurrentUrl().contains("contact") || isDisplayed(subjectDropdown);
        } catch (Exception e) {
            return false;
        }
    }


    public boolean areFormFieldsDisplayed() {
        return isDisplayed(subjectDropdown) && isDisplayed(emailInput) && isDisplayed(messageArea);
    }

    public void selectSubject(String subjectText) {
        selectOptionByVisibleText(subjectDropdown, subjectText);
    }

    public void enterEmail(String email) {
        type(emailInput, email);
    }

    public void enterMessage(String message) {
        type(messageArea, message);
    }

    public void clickSend() {
        click(sendButton);
    }

    public String getErrorMessage() {
        return getText(errorMessageAlert);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessageAlert);
    }

    public String getSuccessMessage() {
        return getText(successMessageAlert);
    }

    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessageAlert);
    }
}
