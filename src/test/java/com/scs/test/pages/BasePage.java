package com.scs.test.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Base page object providing common functionality for all page objects.
 * All page objects should extend this class.
 */
public abstract class BasePage extends PageObject {

    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(15);

    /**
     * Wait for an element to be visible and return it.
     */
    protected WebElementFacade waitForElementVisible(String xpath) {
        return find(By.xpath(xpath)).waitUntilVisible();
    }

    /**
     * Wait for an element to be clickable and click it.
     */
    protected void waitAndClick(String xpath) {
        find(By.xpath(xpath)).waitUntilClickable().click();
    }

    /**
     * Wait for an element and type text into it.
     */
    protected void waitAndType(String xpath, String text) {
        find(By.xpath(xpath)).waitUntilVisible().type(text);
    }

    /**
     * Check if an element is currently visible on the page.
     */
    protected boolean isElementVisible(String xpath) {
        return find(By.xpath(xpath)).isVisible();
    }

    /**
     * Wait for the page to fully load.
     */
    public void waitForPageToLoad() {
        waitFor(ExpectedConditions.jsReturnsValue(
                "return document.readyState === 'complete' ? 'complete' : null"));
    }
}
