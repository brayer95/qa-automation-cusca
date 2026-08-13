package com.cuscatlan.base;

import com.aventstack.extentreports.Status;
import com.cuscatlan.driver.DriverManager;
import com.cuscatlan.utils.ExtentReportManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;

public abstract class BaseTest {

    @BeforeSuite
    public void setupSuite() {
        ExtentReportManager.getExtentReports();
    }

    @BeforeMethod
    @Parameters({"browser"})
    public void setupMethod(@Optional("chrome") String browser, Method method) {
        DriverManager.initializeDriver(browser);
        ExtentReportManager.createTest(method.getName(), "Ejecucion del test: " + method.getName());
    }

    @AfterMethod
    public void teardownMethod(ITestResult result) {
        WebDriver driver = DriverManager.getDriver();
        if (result.getStatus() == ITestResult.FAILURE) {
            ExtentReportManager.getTest().log(Status.FAIL, "Test Fallido: " + result.getThrowable().getMessage());
            if (driver != null) {
                try {
                    String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                    ExtentReportManager.getTest().addScreenCaptureFromBase64String(base64Screenshot, "Captura al Fallar");
                } catch (Exception e) {
                    ExtentReportManager.getTest().log(Status.WARNING, "No se pudo tomar la captura de pantalla: " + e.getMessage());
                }
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            ExtentReportManager.getTest().log(Status.PASS, "Test Exitoso");
        } else if (result.getStatus() == ITestResult.SKIP) {
            ExtentReportManager.getTest().log(Status.SKIP, "Test Omitido");
        }

        DriverManager.quitDriver();
    }

    @AfterSuite
    public void teardownSuite() {
        ExtentReportManager.flushReports();
    }
}
