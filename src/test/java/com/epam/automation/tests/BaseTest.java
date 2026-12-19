package com.epam.automation.tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import com.epam.automation.driver.DriverManager;
import com.epam.automation.pages.LoginPage;
import com.epam.automation.config.ConfigReader;

public class BaseTest {

    @BeforeMethod
    public void setUp() {

        DriverManager.initializeDriver();

        DriverManager.getDriver().get(
            ConfigReader.getProperty("url"));
       
    }

    @AfterMethod
    public void tearDown() {

        DriverManager.unload();
    }
}