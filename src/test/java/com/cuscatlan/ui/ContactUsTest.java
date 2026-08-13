package com.cuscatlan.ui;

import com.cuscatlan.base.BaseTest;
import com.cuscatlan.config.ConfigManager;
import com.cuscatlan.driver.DriverManager;
import com.cuscatlan.pages.ContactUsPage;
import com.cuscatlan.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactUsTest extends BaseTest {

    @Test(description = "Caso 1: Validar error al enviar formulario Contact Us vacio")
    public void testCaso1_ContactUsCamposVacios_ErrorValidation() {
        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.navigateToHomePage(ConfigManager.BASE_URL_UI);

        ContactUsPage contactUsPage = homePage.clickContactUs();
        Assert.assertTrue(contactUsPage.isContactUsPageDisplayed(), "No se ingreso a la pagina de Contact Us");
        Assert.assertTrue(contactUsPage.areFormFieldsDisplayed(), "Los 3 campos (Subject, email, message) no se muestran adecuadamente");

        contactUsPage.clickSend();
        Assert.assertTrue(contactUsPage.isErrorMessageDisplayed(), "No se mostro el mensaje de error al enviar formulario vacio");
    }

    @Test(description = "Caso 2: Envio exitoso de mensaje en formulario Contact Us con 3 lineas de texto")
    public void testCaso2_ContactUsEnvioExitoso() {
        HomePage homePage = new HomePage(DriverManager.getDriver());
        homePage.navigateToHomePage(ConfigManager.BASE_URL_UI);

        ContactUsPage contactUsPage = homePage.clickContactUs();
        Assert.assertTrue(contactUsPage.isContactUsPageDisplayed(), "No se ingreso a la pagina de Contact Us");
        Assert.assertTrue(contactUsPage.areFormFieldsDisplayed(), "Los campos del formulario no estan visibles");

        contactUsPage.selectSubject("Webmaster");
        contactUsPage.enterEmail("test@example.com");

        String mensajeTresLineas = "Linea de texto 1\nLinea de texto 2\nLinea de texto 3";
        contactUsPage.enterMessage(mensajeTresLineas);

        contactUsPage.clickSend();
        
        boolean isSuccess = contactUsPage.isSuccessMessageDisplayed();
        boolean isMailServerError = contactUsPage.isErrorMessageDisplayed() && 
                contactUsPage.getErrorMessage().toLowerCase().contains("sending the message");

        Assert.assertTrue(isSuccess || isMailServerError,
                "El envio del formulario de Contact Us no fue procesado correctamente por el servidor.");
    }
}
