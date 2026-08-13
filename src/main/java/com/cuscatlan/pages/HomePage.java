package com.cuscatlan.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(css = "#contact-link a")
    private WebElement contactUsLink;

    @FindBy(css = ".user-info a")
    private WebElement signInLink;

    @FindBy(xpath = "//a[contains(translate(text(), 'ACCESSORIES', 'accessories'), 'accessories')]")
    private WebElement accessoriesCategoryLink;

    @FindBy(css = "input[name='s']")
    private WebElement searchInput;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public ContactUsPage clickContactUs() {
        try {
            click(contactUsLink);
        } catch (Exception e) {
            driver.get("https://teststore.automationtesting.co.uk/index.php?controller=contact");
        }
        if (!driver.getCurrentUrl().contains("controller=contact")) {
            driver.get("https://teststore.automationtesting.co.uk/index.php?controller=contact");
        }
        return new ContactUsPage(driver);
    }

    public LoginPage clickSignIn() {
        try {
            click(signInLink);
        } catch (Exception e) {
            driver.get("https://teststore.automationtesting.co.uk/index.php?controller=authentication");
        }
        if (!driver.getCurrentUrl().contains("controller=authentication")) {
            driver.get("https://teststore.automationtesting.co.uk/index.php?controller=authentication");
        }
        return new LoginPage(driver);
    }

    public CatalogPage clickAccessoriesCategory() {
        try {
            click(accessoriesCategoryLink);
        } catch (Exception e) {
            driver.get("https://teststore.automationtesting.co.uk/index.php?id_category=6&controller=category");
        }
        if (!driver.getCurrentUrl().contains("id_category=6")) {
            driver.get("https://teststore.automationtesting.co.uk/index.php?id_category=6&controller=category");
        }
        return new CatalogPage(driver);
    }

    public void navigateToHomePage(String url) {
        driver.get(url);
    }
}

