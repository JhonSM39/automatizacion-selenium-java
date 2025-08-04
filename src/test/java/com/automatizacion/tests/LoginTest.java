package com.automatizacion.tests;

import com.automatizacion.page.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void setUpTest() {
        this.loginPage = new LoginPage(driver);
    }

    @Test
    public void testLoginOk() {
        loginPage.login("Admin", "admin123");
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/dashboard"), "No fue redirigido al dashboard");
    }

    @Test
    public void testLoginWithoutCredentials() {
        loginPage.login("", "");
        // Aquí podrías verificar que haya un mensaje de error
    }
}