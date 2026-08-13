package com.cuscatlan.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CatalogPage extends BasePage {

    @FindBy(css = ".select-title, button.select-title")
    private WebElement sortDropdownTrigger;

    @FindBy(xpath = "//a[contains(text(), 'Name, A to Z') or contains(text(), 'Nombre, A a Z')]")
    private WebElement sortAtoZOption;

    @FindBy(css = ".js-product-miniature, article.product-miniature, .product-item, div.product-item")
    private List<WebElement> productList;

    public CatalogPage(WebDriver driver) {
        super(driver);
    }

    public void sortProductsByNameAtoZ() {
        try {
            click(sortDropdownTrigger);
            click(sortAtoZOption);
            // Esperar re-render de la lista de productos
            Thread.sleep(1500);
        } catch (Exception e) {
            // Alternativa navegando por parametro URL si el dropdown JS falla
            String currentUrl = driver.getCurrentUrl();
            if (!currentUrl.contains("order=product.name.asc")) {
                String separator = currentUrl.contains("?") ? "&" : "?";
                driver.get(currentUrl + separator + "order=product.name.asc");
            }
        }
    }

    public String getFirstProductName() {
        // Esperar a que carguen los productos
        long startTime = System.currentTimeMillis();
        long timeout = 10000; // 10 segundos
        
        while (productList.isEmpty() && (System.currentTimeMillis() - startTime) < timeout) {
            try {
                Thread.sleep(500);
                // Refrescar la lista de productos
                productList = driver.findElements(By.cssSelector(".js-product-miniature, article.product-miniature, .product-item, div.product-item"));
            } catch (Exception e) {
                // Continuar esperando
            }
        }
        
        if (!productList.isEmpty()) {
            WebElement firstProduct = productList.get(0);
            WebElement titleEl = null;
            try {
                titleEl = firstProduct.findElement(By.cssSelector(".product-title a, .h3.product-title a"));
            } catch (Exception e) {
                try {
                    titleEl = firstProduct.findElement(By.cssSelector(".product-name a, .product-title, h2.product-name"));
                } catch (Exception ex) {
                    titleEl = firstProduct.findElement(By.tagName("a"));
                }
            }
            return titleEl.getText().trim();
        }
        throw new IllegalStateException("No se encontraron productos en el catalogo después de esperar 10 segundos");
    }

    public String getFirstProductPrice() {
        // Esperar a que carguen los productos si aún no están disponibles
        long startTime = System.currentTimeMillis();
        long timeout = 10000; // 10 segundos
        
        while (productList.isEmpty() && (System.currentTimeMillis() - startTime) < timeout) {
            try {
                Thread.sleep(500);
                productList = driver.findElements(By.cssSelector(".js-product-miniature, article.product-miniature, .product-item, div.product-item"));
            } catch (Exception e) {
                // Continuar esperando
            }
        }
        
        if (!productList.isEmpty()) {
            WebElement firstProduct = productList.get(0);
            WebElement priceEl = null;
            try {
                priceEl = firstProduct.findElement(By.cssSelector(".price, span.price"));
            } catch (Exception e) {
                try {
                    priceEl = firstProduct.findElement(By.cssSelector(".price-box, .actual-price, span[class*='price']"));
                } catch (Exception ex) {
                    priceEl = firstProduct.findElement(By.xpath(".//span[contains(., '$') or contains(., '\\$')]"));
                }
            }
            return priceEl.getText().trim();
        }
        throw new IllegalStateException("No se encontraron productos en el catalogo después de esperar 10 segundos");
    }

    public ProductDetailsPage clickFirstProduct() {
        // Esperar a que carguen los productos si aún no están disponibles
        long startTime = System.currentTimeMillis();
        long timeout = 10000; // 10 segundos
        
        while (productList.isEmpty() && (System.currentTimeMillis() - startTime) < timeout) {
            try {
                Thread.sleep(500);
                productList = driver.findElements(By.cssSelector(".js-product-miniature, article.product-miniature, .product-item, div.product-item"));
            } catch (Exception e) {
                // Continuar esperando
            }
        }
        
        if (!productList.isEmpty()) {
            WebElement firstProduct = productList.get(0);
            WebElement productTitleLink = null;
            try {
                productTitleLink = firstProduct.findElement(By.cssSelector(".product-title a, .h3.product-title a"));
            } catch (Exception e) {
                try {
                    productTitleLink = firstProduct.findElement(By.cssSelector(".product-name a, .product-title"));
                } catch (Exception ex) {
                    productTitleLink = firstProduct.findElement(By.xpath(".//a[@href]"));
                }
            }
            click(productTitleLink);
            return new ProductDetailsPage(driver);
        }
        throw new IllegalStateException("No se encontraron productos para hacer clic después de esperar 10 segundos");
    }
}
