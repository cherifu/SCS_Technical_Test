/*
 * (C) Copyright 2024 Boni Garcia (https://bonigarcia.github.io/)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */
package io.github.bonigarcia.selenium.bidi.action;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

class ChromeAddContactTest {
    private static final String CONTACTS_TAB = "//span[text()='Contacts']";
    private static final String SIGN_IN = "(//span[text()='Sign in'])[1]";
    private static final String HOME_PAGE_TEXT = "(//span[text()='DEV: Taste of the Ozarks'])[1]";
    private static final String LOGIN_BUTTON = "//a[text()='Log In']";
    private static final String USERNAME_INPUT = "//input[contains(@name,'username')]";
    private static final String PASSWORD_INPUT = "//input[contains(@name,'password')]";
    private static final String LANDING_PAGE_LOGIN_BUTTON = "//button[text()='Log In']";


    WebDriver driver;

    @BeforeEach
    void setup() {
        ChromeOptions options = new ChromeOptions();
        options.enableBiDi();
        driver = new ChromeDriver(options);

    }

    @Test
    void test()  {

        driver.get(
                "https://qa.devtest.reservecloud.com");
        String username = "";
        String password = "";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement userNameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(USERNAME_INPUT)));
        userNameInput.sendKeys(username);
        WebElement loginButton = driver.findElement(By.xpath(LANDING_PAGE_LOGIN_BUTTON));

        loginButton.click();




        WebElement passwordInput = driver.findElement(By.xpath(PASSWORD_INPUT));

        WebElement SignInButton = driver.findElement(By.xpath(SIGN_IN));

        passwordInput.sendKeys(password);
        SignInButton.click();
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(HOME_PAGE_TEXT))
        );

        WebElement contactsTabElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(CONTACTS_TAB))
        );
        contactsTabElement.click();

    }

    @AfterEach
    void teardown() {
       // driver.quit();
    }

}
