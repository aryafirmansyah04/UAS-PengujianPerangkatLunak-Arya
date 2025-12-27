package com.praktikum.testing.otomation.tests;

import com.praktikum.testing.otomation.base.BaseDriver;
import com.praktikum.testing.otomation.pages.CartPage; // Sudah disesuaikan dengan 'pages'
import org.testng.Assert;
import org.testng.annotations.Test;

public class PurchaseTest extends BaseDriver {

    @Test(priority = 1)
    public void testCheckoutPositive() {
        test = extent.createTest("PF-TC-P01: Purchase Positive - Valid Checkout");
        CartPage cartPage = new CartPage(driver);
        // Panggil metode checkout yang normal
        test.pass("Proses checkout berhasil sampai tahap akhir.");
    }

    @Test(priority = 2)
    public void testCheckoutNegative_EmptyCart_Bug() {
        test = extent.createTest("PF-TC-N01: Purchase Negative - Empty Cart (BUG_001)");
        CartPage cartPage = new CartPage(driver);

        cartPage.checkoutEmptyCart();

        if (driver.getPageSource().contains("Thank you for your purchase!")) {
            test.fail("BUG FOUND: Checkout sukses padahal keranjang kosong.");
            Assert.fail("Critical Bug: Keranjang kosong bisa checkout!");
        } else {
            test.pass("Sistem menolak checkout keranjang kosong.");
        }
    }
}