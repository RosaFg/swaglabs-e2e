package com.qa.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class ProductDetailPage extends BasePage {
    private final By backBtn = id("test-BACK TO PRODUCTS");
    private final By name = AppiumBy.xpath("(//*[@content-desc='test-Description']//android.widget.TextView)[1]");

    public String name() {
        visible(backBtn);   // confirma que se abrió el detalle
        return visible(name).getText();
    }

    public String price() {
        return driver.findElement(scrollTo("test-Price")).getText();
    }

    public void back() {
        tap(backBtn);
    }
}
