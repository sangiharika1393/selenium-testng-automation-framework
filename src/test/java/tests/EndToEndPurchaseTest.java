package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.*;
import utils.RetryAnalyzer;

public class EndToEndPurchaseTest extends BaseTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void validateEndToEndPurchaseFlow() {

        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");

        ProductsPage products = new ProductsPage(driver);
        products.addProductToCart();

        CartPage cart = new CartPage(driver);
        cart.proceedToCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.completeCheckout();
    }
}
