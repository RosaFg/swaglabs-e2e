package com.qa.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private final By username = id("test-Username");
    private final By password = id("test-Password");
    private final By loginBtn = id("test-LOGIN");
    private final By errorMsg = AppiumBy.xpath("//*[@content-desc='test-Error message']//android.widget.TextView");

    public boolean isDisplayed() {
        return visible(loginBtn).isDisplayed();
    }

    public void login(String user, String pass) {
        type(username, user);
        type(password, pass);
        tap(loginBtn);
    }

    public String error() {
        return visible(errorMsg).getText();
    }
}
