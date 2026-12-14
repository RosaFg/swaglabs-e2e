package com.qa.hooks;

import com.qa.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;

public class Hooks {

    @Before
    public void setUp() throws Exception {
        DriverManager.start();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (DriverManager.get() != null) {
            byte[] shot = DriverManager.get().getScreenshotAs(OutputType.BYTES);
            scenario.attach(shot, "image/png", scenario.getName());
        }
        DriverManager.quit();
    }
}
