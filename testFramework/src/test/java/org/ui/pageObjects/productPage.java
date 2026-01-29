package org.ui.pageObjects;

import dev.failsafe.internal.util.Assert;
import lombok.SneakyThrows;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.ui.confgurations.Base;
import org.ui.objects.Product;
import org.ui.utilities.helpfullUtilites;

public class productPage extends Base {
    By addToCartButton = By.cssSelector(".btn.btn-success.btn-lg");
    By productName = By.className("name");
    By productPrice = By.className("price-container");
    By productDescription = By.cssSelector(".description.description-tabs");
    By productPage = By.cssSelector(".product-content.product-wrap.clearfix.product-deatil");

    public void waitForProductPageToLoad() {
        fluentWait().until(ExpectedConditions.visibilityOfElementLocated(productPage));
    }

    public void addToCart() {
        fluentWait().until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }


    public boolean verifyProductDetails(Product product) {
        return verifyProductNameMatches(product) && verifyProductPriceMatches(product) && verifyProductDescriptionMatches(product);
    }

    private Double getProductPrice() {
        String productPriceString = fluentWait().until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText();
        return new helpfullUtilites().returnStringAsDouble(productPriceString);
    }

    private String getProductDetails() {
        return webDriver().findElement(productDescription).findElement(By.tagName("p")).getText();
    }

    private String getProductName() {
        return fluentWait().until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
    }

    public boolean verifyProductNameMatches(Product product) {
        return product.getName().equals(getProductName());
    }

    public boolean verifyProductPriceMatches(Product product) {
        return product.getPrice() == getProductPrice();
    }

    public boolean verifyProductDescriptionMatches(Product product) {
        return product.getDescription().equals(getProductDetails());
    }

}


