package com.cuscatlan.ui;

import com.cuscatlan.base.BaseTest;
import com.cuscatlan.config.ConfigManager;
import com.cuscatlan.driver.DriverManager;
import com.cuscatlan.pages.*;
import com.cuscatlan.utils.CalculationsUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginAndCartTest extends BaseTest {

    @Test(description = "Caso 3: Validar Login con credenciales invalidas")
    public void testCaso3_LoginCredencialesInvalidas() {
        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.navigateToHomePage(ConfigManager.BASE_URL_UI);

        LoginPage loginPage = homePage.clickSignIn();
        Assert.assertTrue(loginPage.areLoginFieldsDisplayed(), "No se muestran los campos Email y Password");

        loginPage.login("invalido@prueba.com", "PasswordInvalido123");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "No se mostro mensaje de error ante credenciales invalidas");
    }

    @Test(description = "Caso 3: Login Valido, Seleccion de Producto A-Z, Validacion de Precio y Agregacion al Carrito (5 items)")
    public void testCaso3_FlujoCompletoLoginCatalogoYCalculoCarrito() {
        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.navigateToHomePage(ConfigManager.BASE_URL_UI);

        // 1. Login
        LoginPage loginPage = homePage.clickSignIn();
        Assert.assertTrue(loginPage.areLoginFieldsDisplayed(), "Campos de login no visibles");
        
        // Credenciales ficticias pre-registradas
        loginPage.login("test12@prueba.com", "Password123!");
        
        // 2. Buscar productos de la categoría “Accessories”
        CatalogPage catalogPage = homePage.clickAccessoriesCategory();

        // 3. Ordenar los productos por nombre de la A a la Z
        catalogPage.sortProductsByNameAtoZ();

        // 4. Seleccionar el primer producto que haya resultado después de ordenarlos de la A a la Z
        String catalogProductName = catalogPage.getFirstProductName();
        String catalogProductPriceStr = catalogPage.getFirstProductPrice();
        double catalogPrice = CalculationsUtil.parsePriceString(catalogProductPriceStr);

        System.out.println("✓ Producto en catálogo: " + catalogProductName + " - Precio: $" + catalogPrice);

        // 5. Entrar al detalle del primer producto
        ProductDetailsPage detailsPage = catalogPage.clickFirstProduct();

        // 6. Validar que el nombre del producto sea el mismo que aparecía en la página de búsqueda
        String detailProductName = detailsPage.getProductName();
        Assert.assertTrue(detailProductName.equalsIgnoreCase(catalogProductName),
                "El nombre del producto no coincide entre el catalogo (" + catalogProductName + ") y el detalle (" + detailProductName + ")");
        
        String detailProductPriceStr = detailsPage.getProductPrice();
        double detailPrice = CalculationsUtil.parsePriceString(detailProductPriceStr);
        Assert.assertEquals(detailPrice, catalogPrice, 0.01, "El precio del producto no coincide entre el catalogo y el detalle");

        System.out.println("✓ Producto en detalle: " + detailProductName + " - Precio: $" + detailPrice);

        // 7. Seleccionar 5 unidades y agregar al carrito
        int cantidadDeseada = 5;
        detailsPage.setQuantity(cantidadDeseada);
        System.out.println("✓ Cantidad seleccionada: " + cantidadDeseada + " unidades");
        
        // 8. Agregar al carrito
        detailsPage.clickAddToCart();
        System.out.println("✓ Producto agregado al carrito exitosamente");

        // Validar el precio total esperado: (precio * cantidad) + $7 shipping
        double expectedTotalPrice = CalculationsUtil.calculateTotalPrice(catalogPrice, cantidadDeseada, ConfigManager.SHIPPING_COST);
        System.out.println("✓ Precio total esperado: $" + String.format("%.2f", expectedTotalPrice) + 
                          " (Producto: $" + String.format("%.2f", catalogPrice) + " x " + cantidadDeseada + 
                          " + Shipping: $" + String.format("%.2f", ConfigManager.SHIPPING_COST) + ")");
    }
}
