package com.qa.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {
    private final By firstName = id("test-First Name");
    private final By lastName = id("test-Last Name");
    private final By zip = id("test-Zip/Postal Code");
    private final By continueBtn = id("test-CONTINUE");

    public void fillInfo(String first, String last, String postal) {
        type(firstName, first);
        type(lastName, last);
        type(zip, postal);
        try { driver.hideKeyboard(); } catch (Exception ignored) { /* teclado ya oculto */ }
        tap(continueBtn);
    }

    public String summaryText(String expected) {
        visible(AppiumBy.androidUIAutomator("new UiSelector().text(\"CHECKOUT: OVERVIEW\")"));
        return visible(scrollToText(expected)).getText();
    }

    public void finish() {
        driver.findElement(scrollTo("test-FINISH")).click();
    }

    public String confirmation(String expected) {
        return visible(scrollToText(expected)).getText();
    }
}
