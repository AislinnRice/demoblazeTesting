package org.ui.pageObjects;

import dev.failsafe.internal.util.Assert;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.ui.confgurations.Base;
import org.ui.objects.Product;
import org.ui.utilities.helpfullUtilites;

import java.util.ArrayList;
import java.util.List;

public class cartPage extends Base {
    By cartProductLocator = By.cssSelector(".col-lg-8");
    By cartTableLocator = By.className("table-responsive");
    By productRowLocator = By.className("success");
    By totalPriceLocator = By.id("totalp");

    helpfullUtilites helpfullUtilites = new helpfullUtilites();


    public void verifyCartPage(){
       String productHeaderText =  fluentWait().until(ExpectedConditions.visibilityOfElementLocated(cartProductLocator)).getText();
        Assert.isTrue(productHeaderText.contains("Product"), "Product not found in cart");
    }


    public WebElement getProductRow(Product product){
        String productName = product.getName();
        List<WebElement> cartProductRows = webDriver().findElement(cartTableLocator).findElements(productRowLocator);

        for(WebElement productTableRow : cartProductRows){
            if(productTableRow.getText().contains(productName)){
                return productTableRow;
            }
        }
        return null;

    }

    public void deleteProductFromCart(Product product){
        List<WebElement> productColumns = getProductRow(product).findElements(By.tagName("td"));
        productColumns.get(3).findElement(By.tagName("a")).click();
        waitForPageToLoad();
    }

    private String getProductNameFromTable(WebElement  productRow){
        List<WebElement> productColumns=  productRow.findElements(By.tagName("td"));
        return  productColumns.get(1).getText();
    }

    private double getProductPriceFromTable(WebElement  productRow){
        List<WebElement> productColumns=  productRow.findElements(By.tagName("td"));
        return Double.parseDouble(productColumns.get(2).getText());
    }

    @SneakyThrows
    public void verifyExpectedProductInCart(ArrayList<Product> expectedProducts){
        Thread.sleep(4000);
        waitForPageAndElement(cartTableLocator);
        for(Product product : expectedProducts) {
            WebElement productRow = getProductRow(product);
            if (productRow == null) {
                Assertions.fail("Product not found in cart");
            } else {
                Assertions.assertEquals(product.getName(), getProductNameFromTable(productRow), "Product price does not match");
                Assertions.assertEquals(product.getPrice(), getProductPriceFromTable(productRow), "Product price does not match");
            }
        }
        }

        @SneakyThrows
        public boolean verifyTotalValue(List<Product> products){
        Thread.sleep(2000);
        double  totalPriceOfGoods = new Product().calculateTotalPrice(products);
        waitForPageAndElement(cartTableLocator);
        String totalAsString = fluentWait().until(ExpectedConditions.visibilityOfElementLocated(totalPriceLocator)).getText();
        return totalPriceOfGoods == helpfullUtilites.returnStringAsDouble(totalAsString);
        }
    }

