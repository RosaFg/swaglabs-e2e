package com.qa.pages;

import org.openqa.selenium.By;

public class CartPage extends BasePage {
    private final By item = id("test-Item");

    private final By title = io.appium.java_client.AppiumBy.androidUIAutomator("new UiSelector().text(\"YOUR CART\")");

    public int itemCount() {
        visible(title);   // asegura que ya estamos en el carrito, no en el catálogo
        visible(item);
        return driver.findElements(item).size();
    }

    public void removeFirst() {
        visible(title);   // esperar a estar en el carrito, no en el catálogo
        visible(item);
        tap(id("test-REMOVE"));
    }

    public boolean isEmpty() {
        visible(title);
        return wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(id("test-REMOVE")));
    }

    public void continueShopping() {
        visible(title);
        driver.findElement(scrollTo("test-CONTINUE SHOPPING")).click();
    }

    public void checkout() {
        driver.findElement(scrollTo("test-CHECKOUT")).click();
    }
}
