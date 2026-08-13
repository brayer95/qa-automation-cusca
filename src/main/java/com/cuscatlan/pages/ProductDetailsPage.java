package com.cuscatlan.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailsPage extends BasePage {

    @FindBy(css = "h1[itemprop='name'], h1.h1")
    private WebElement productNameTitle;

    @FindBy(css = ".current-price span[itemprop='price'], .current-price span, .current-price .price")
    private WebElement productPriceSpan;

    @FindBy(css = "#quantity_wanted")
    private WebElement quantityInput;

    @FindBy(css = "button.add-to-cart")
    private WebElement addToCartButton;

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(productNameTitle);
    }

    public String getProductPrice() {
        return getText(productPriceSpan);
    }

    public void setQuantity(int quantity) {
        waitForVisibility(quantityInput);
        // Limpiar el campo usando select all y backspace para inputs con JS listener
        quantityInput.sendKeys(Keys.CONTROL + "a");
        quantityInput.sendKeys(Keys.BACK_SPACE);
        quantityInput.sendKeys(String.valueOf(quantity));
    }

    public void clickAddToCart() {
        try {
            waitForVisibility(addToCartButton);
            scrollToElement(addToCartButton);
            Thread.sleep(500);
            click(addToCartButton);
        } catch (Exception e) {
            System.out.println("Error haciendo click en Add to Cart: " + e.getMessage());
            try {
                WebElement altButton = driver.findElement(By.xpath("//button[contains(text(), 'Add to cart') or contains(@class, 'add-to-cart')]"));
                click(altButton);
            } catch (Exception ex) {
                System.out.println("No se pudo encontrar botón Add to Cart: " + ex.getMessage());
            }
        }
    }
}
