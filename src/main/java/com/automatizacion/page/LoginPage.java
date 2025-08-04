package com.automatizacion.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By userNameLogin = By.name("username");
    private final By passwordLogin = By.name("password");
    private final By buttonLogin = By.className("orangehrm-login-button");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        enterText(userNameLogin, username);
        enterText(passwordLogin, password);
        click(buttonLogin);
    }
}