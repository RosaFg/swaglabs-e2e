package com.qa.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class ProductsPage extends BasePage {
    private final By title = AppiumBy.androidUIAutomator("new UiSelector().text(\"PRODUCTS\")");
    private final By firstAddToCart = AppiumBy.xpath("(//*[@content-desc='test-ADD TO CART'])[1]");
    private final By cart = id("test-Cart");

    public boolean isDisplayed() {
        return visible(title).isDisplayed();
    }

    public void addFirstProduct() {
        tap(firstAddToCart);
    }

    /** Al agregar uno, su botón cambia a REMOVE, así que el siguiente "ADD TO CART" es el próximo producto. */
    public void addFirstProducts(int n) {
        for (int i = 0; i < n; i++) {
            tap(firstAddToCart);
        }
    }

    public String cartBadge() {
        return visible(AppiumBy.xpath("//*[@content-desc='test-Cart']//android.widget.TextView")).getText();
    }

    public void logout() {
        tap(id("test-Menu"));
        tap(id("test-LOGOUT"));
    }

    public void openCart() {
        tap(cart);
    }
}
