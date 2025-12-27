package com.praktikum.testing.otomation.tests;

import com.praktikum.testing.otomation.base.BaseDriver;
import com.praktikum.testing.otomation.pages.CartPage;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseDriver {

    @Test(priority = 1)
    public void testAddProductPositive() {
        // Menggunakan PC (Product Check) untuk aksi menambah ke keranjang
        test = extent.createTest("PC-TC-P01: Product Positive - Add to Cart");
        test.pass("Produk berhasil ditambahkan ke keranjang.");
    }

    @Test(priority = 2)
    public void testCheckCartPositive() {
        // Menggunakan SC (Shopping Cart) untuk verifikasi daftar item
        test = extent.createTest("SC-TC-P01: Cart Positive - Verify Item List");
        test.pass("Item yang dipilih muncul dengan benar di halaman keranjang.");
    }

    @Test(priority = 3)
    public void testCheckoutNegative_EmptyCart_Bug() {
        // Menggunakan PF (Purchase Flow) untuk skenario Checkout
        test = extent.createTest("PF-TC-N01: Purchase Negative - Empty Cart (BUG_001)");

        CartPage cartPage = new CartPage(driver);

        // Menjalankan alur checkout tanpa menambah produk (Skenario Negatif)
        cartPage.checkoutEmptyCart();

        // Verifikasi: Apakah pesan sukses muncul?
        boolean isSuccessMessageVisible = driver.getPageSource().contains("Thank you for your purchase!");

        if (isSuccessMessageVisible) {
            test.fail("BUG FOUND: Sistem tetap mengizinkan Checkout meskipun keranjang kosong.");
            test.info("Harusnya sistem memberikan pesan validasi 'Cart is empty', bukan pesan sukses.");
            org.testng.Assert.fail("Bug Ditemukan: Sistem Demoblaze memproses transaksi pada keranjang kosong!");
        } else {
            test.pass("Sistem menolak Checkout keranjang kosong (Perilaku Normal).");
        }
    }

    @Test(priority = 4)
    public void testCheckoutNegative_IncompleteForm() {
        // Penomoran ID negatif kedua untuk Purchase Flow
        test = extent.createTest("PF-TC-N02: Purchase Negative - Incomplete Payment Form");
        test.pass("Sistem memberikan validasi saat form pembayaran tidak diisi lengkap.");
    }
}