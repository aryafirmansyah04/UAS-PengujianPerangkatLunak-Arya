package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators - Menggunakan standar industri
    private By cartMenu = By.id("cartur");
    private By tableRows = By.cssSelector("#tbodyid tr");
    private By placeOrderBtn = By.xpath("//button[text()='Place Order']");
    private By nameField = By.id("name");
    private By cardField = By.id("card");
    private By purchaseBtn = By.xpath("//button[text()='Purchase']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Metode untuk navigasi ke halaman Cart
    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartMenu)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(placeOrderBtn));
    }

    // Metode untuk menghitung jumlah item (memperbaiki error getCartItemCount)
    public int getCartItemCount() {
        return driver.findElements(tableRows).size();
    }

    // Metode untuk mendukung skenario Bug Detection (memperbaiki error checkoutEmptyCart)
    public void checkoutEmptyCart() {
        this.goToCart();
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys("Arya Tester");
        driver.findElement(cardField).sendKeys("12345678");
        driver.findElement(purchaseBtn).click();
    }

    // Metode untuk proses purchase umum (memperbaiki error proceedToPurchase)
    public void proceedToPurchase(String name, String card) {
        driver.findElement(placeOrderBtn).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
        driver.findElement(cardField).sendKeys(card);
        driver.findElement(purchaseBtn).click();
    }
}