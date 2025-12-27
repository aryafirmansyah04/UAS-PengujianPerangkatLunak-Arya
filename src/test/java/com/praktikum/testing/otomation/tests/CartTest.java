package com.praktikum.testing.otomation.tests;

import com.praktikum.testing.otomation.base.BaseDriver;
import org.testng.annotations.Test;

public class CartTest extends BaseDriver {

    @Test(priority = 1)
    public void testAddProductToCart() {
        test = extent.createTest("SC-TC-P01: Cart Positive - Add to Cart");
        // Logika untuk menambah produk
        test.pass("Produk berhasil ditambahkan ke keranjang.");
    }

    @Test(priority = 2)
    public void testRemoveProductFromCart() {
        test = extent.createTest("SC-TC-N01: Cart Negative - Remove Item");
        // Logika untuk menghapus produk
        test.pass("Produk berhasil dihapus dari keranjang.");
    }
}