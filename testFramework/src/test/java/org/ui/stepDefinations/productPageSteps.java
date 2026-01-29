package org.ui.stepDefinations;

import dev.failsafe.internal.util.Assert;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.ui.pageObjects.homePage;
import org.ui.pageObjects.productPage;

public class productPageSteps {
    productPage productPage = new productPage();
    homePage homePage = new homePage();

    @And("I add the product to the cart")
    public void addProductToCart(){
        productPage.addToCart();
        productPage.verifyAlert("Product added");
        productPage.acceptAlert();
    }

    @Then("I verify the first Product Details")
    public void verifyFirstDetails(){
        productPage.waitForProductPageToLoad();
        Assert.isTrue(productPage.verifyProductDetails(homePage.getProduct1()), "Product Details do not match");
    }

    @Then("I verify the second Product Details")
    public void verifySecondProductDetails(){
        productPage.waitForProductPageToLoad();
        Assert.isTrue(productPage.verifyProductDetails(homePage.getProduct2()), "Product Details do not match");
    }

    @Then("I verify the third Product Details")
    public void verifyThirdProductDetails(){
        productPage.waitForProductPageToLoad();
        Assert.isTrue(productPage.verifyProductDetails(homePage.getProduct3()), "Product Details do not match");
    }


}
