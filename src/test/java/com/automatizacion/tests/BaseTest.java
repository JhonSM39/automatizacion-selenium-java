package com.automatizacion.tests;

import com.automatizacion.factory.DriverFactory;
import com.automatizacion.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.getDriver();
        String url = ConfigReader.get("base.url");
        driver.get(url);
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}