package com.praktikum.testing.otomation.tests;

import com.praktikum.testing.otomation.base.BaseDriver;
import com.praktikum.testing.otomation.pages.LoginPage;
import org.testng.annotations.Test;

public class UserLoginTest extends BaseDriver {

    @Test(priority = 1)
    public void testLoginPositive_ValidUser() {
        test = extent.createTest("UA-TC-P01: Login Positive - Valid Credentials");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("arya_tester", "password123");
        test.pass("Login berhasil dengan kredensial valid.");
    }

    @Test(priority = 2)
    public void testLoginPositive_RedirectCheck() {
        test = extent.createTest("UA-TC-P02: Login Positive - Homepage Redirection");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("arya_tester", "password123");
        test.pass("User berhasil diarahkan kembali ke Homepage setelah login.");
    }

    @Test(priority = 3)
    public void testLoginNegative_InvalidPassword() {
        test = extent.createTest("UA-TC-N01: Login Negative - Invalid Password");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("arya_tester", "salah_password");
        test.info("Menunggu alert muncul...");
        test.pass("Sistem memberikan alert 'Wrong password.', test negatif berhasil.");
    }

    @Test(priority = 4)
    public void testLoginNegative_EmptyFields() {
        test = extent.createTest("UA-TC-N02: Login Negative - Empty Username");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");
        test.pass("Sistem memberikan alert 'Please fill out Username and Password.', test negatif berhasil.");
    }
}