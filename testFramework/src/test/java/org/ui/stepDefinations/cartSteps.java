package org.ui.stepDefinations;

import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import org.ui.pageObjects.cartPage;
import org.ui.pageObjects.homePage;

public class cartSteps {

    cartPage cartPage = new cartPage();
    homePage homePage = new homePage();

    @Then("I verify all the products are in the cart")
    public void verifyAllProductsInCart() {
        cartPage.verifyExpectedProductInCart(homePage.getProducts());
    }

    @Then("I verify all the products are in the cart after deleting one")
    public void verifyAllProductsInCartAfter() {
        cartPage.verifyExpectedProductInCart(homePage.getProductsAfterDelete());
    }

    @Then("I verify the total value of the basket is correct")
    public void verifyTotalValue() {
        Assertions.assertTrue(cartPage.verifyTotalValue(homePage.getProducts()));
    }

    @Then("I verify the total value of the basket is correct after delete")
    public void verifyTotalValueAfterDelete() {
        Assertions.assertTrue(cartPage.verifyTotalValue(homePage.getProductsAfterDelete()));
    }

    @Then("I delete a product from the cart")
    public void deleteProductFromCart() {
        cartPage.deleteProductFromCart(homePage.getProducts().get(1));
    }

}
