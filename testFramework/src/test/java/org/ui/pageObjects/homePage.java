package org.ui.pageObjects;

import lombok.Getter;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.ui.confgurations.Base;
import org.ui.objects.Product;
import org.ui.objects.User;
import org.ui.utilities.jsUtilites;

import java.util.ArrayList;
import java.util.List;

@Getter
public class homePage extends Base {
    By pageHeader = By.id("nava");
    By pageDisplay = By.id("nava");
    By productTable = By.id("tbodyid");
    By productCard = By.className("card-block");
    By cardTitle = By.className("card-title");
    By nextButton = By.id("next2");
    By cartButton = By.id("cartur");
    By signUpButton = By.id("signin2");
    By logInButton = By.id("login2");
    By logOutButton = By.id("logout2");
    By userWelcome = By.id("nameofuser");


    Product product1 = new Product("Samsung galaxy s7", 800, "The Samsung Galaxy S7 is powered by 1.6GHz octa-core it comes with 4GB of RAM. The phone packs 32GB of internal storage that can be expanded up to 200GB via a microSD card.");
    Product product2 = new Product("ASUS Full HD", 230, "ASUS VS247H-P 23.6- Inch Full HD");
    Product product3 = new Product("Sony xperia z5", 320, "Sony Xperia Z5 Dual smartphone was launched in September 2015. The phone comes with a 5.20-inch touchscreen display with a resolution of 1080 pixels by 1920 pixels at a PPI of 424 pixels per inch.");
    ArrayList<Product> products = new ArrayList<>(List.of(product1, product2, product3));
    ArrayList<Product> productsAfterDelete = new ArrayList<>(List.of(product1, product3));


    jsUtilites js = new jsUtilites();


    public void verifyPageHeader() {
        webDriverWait().until(ExpectedConditions.visibilityOfElementLocated(pageHeader));
    }

    public void verifyOnHomePage() {
        webDriverWait().until(ExpectedConditions.visibilityOfElementLocated(pageHeader));
    }

    @SneakyThrows
    public void findProduct(Product product) {
        int count = 0;
        while (!verifyProductIsOnPage(product)) {
            selectNextButton();
            waitForPageAndElement(productTable);
            //not ideal would build a method to wait for the new page to load but cannot find an element Suitabable
            Thread.sleep(2000);
            count++;
            if (count == 2) {
                break;
            }
            System.out.println("Product not found on page, trying again");
        }
    }

    public void clickProduct(Product product) {
        List<WebElement> allProductCardsOnPage = getAllProductCard();
        for (WebElement productCard : allProductCardsOnPage) {
            if (productCard.getText().contains(product.getName())) {
                WebElement productToClick = productCard.findElement(By.className("hrefch"));
                fluentWait().until(ExpectedConditions.elementToBeClickable(productToClick)).click();
                break;
            }
        }
    }


    public void clickCartButton() {
        fluentWait().until(ExpectedConditions.elementToBeClickable(cartButton)).click();
    }

    public boolean verifyProductIsOnPage(Product product) {
        fluentWait().until(ExpectedConditions.visibilityOfElementLocated(productTable));
        List<WebElement> allProductCardsOnPage = getAllProductCard();
        for (WebElement productCard : allProductCardsOnPage) {
            if (productCard.getText().contains(product.getName())) {
                return true;
            }
        }
        return false;
    }

    private List<WebElement> getAllProductCard() {
        return webDriver().findElement(productTable).findElements(cardTitle);
    }

    public void selectNextButton() {
        js.scrollToBottom();
        fluentWait().until(ExpectedConditions.elementToBeClickable(nextButton)).click();
        waitForPageToLoad();
    }

    public void selectHomeButton() {
        fluentWait().until(ExpectedConditions.elementToBeClickable(pageHeader)).click();
    }

    public void clickSignUpButton() {
        fluentWait().until(ExpectedConditions.elementToBeClickable(signUpButton)).click();
    }

    public void clickLoginButton() {
        fluentWait().until(ExpectedConditions.elementToBeClickable(logInButton)).click();
    }

    public void verifyUsersNameOnHomePage(User user) {
        Assertions.assertTrue(fluentWait().until(ExpectedConditions.elementToBeClickable(userWelcome)).getText().contains("Welcome " + user.getUsername()));
    }

}
