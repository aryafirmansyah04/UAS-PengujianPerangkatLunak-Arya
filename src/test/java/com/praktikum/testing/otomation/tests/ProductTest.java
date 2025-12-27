package com.praktikum.testing.otomation.tests;

import com.praktikum.testing.otomation.base.BaseDriver;
import com.praktikum.testing.otomation.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseDriver {

    @Test(priority = 1)
    public void testViewProductDetail_Positive() {
        // Menggunakan TC ID PC (Product Check)
        test = extent.createTest("PC-TC-P01: Product Positive - View Detail");
        ProductPage productPage = new ProductPage(driver);

        productPage.selectFirstProduct();

        // Validasi: Apakah URL berubah ke halaman detail produk?
        boolean isDetailVisible = driver.getCurrentUrl().contains("prod.html");
        if (isDetailVisible) {
            test.pass("Berhasil masuk ke halaman detail produk.");
        } else {
            test.fail("Gagal memuat halaman detail produk.");
            Assert.fail("Detail page not loaded.");
        }
    }

    @Test(priority = 2)
    public void testAddProductToCart_Positive() {
        test = extent.createTest("PC-TC-P02: Product Positive - Add to Cart Function");
        ProductPage productPage = new ProductPage(driver);

        // Pastikan kita ada di halaman detail dulu
        productPage.selectFirstProduct();
        productPage.addProductToCart();

        test.pass("Produk berhasil ditambahkan dan alert dikonfirmasi.");
    }
}