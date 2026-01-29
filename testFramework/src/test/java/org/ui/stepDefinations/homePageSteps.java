package org.ui.stepDefinations;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.ui.objects.Product;
import org.ui.pageObjects.cartPage;
import org.ui.pageObjects.homePage;
import org.ui.pageObjects.signUpPage;

public class homePageSteps {

    homePage homePage = new homePage();
    signUpPage signUpPage = new signUpPage();

    @Given("I am a guest on the Home page")
    public void verifyHomePageHeader() {
        homePage.selectHomeButton();
        homePage.verifyPageHeader();
    }

    @Then("I verify i am on the Home page")
    public void verifyOnHomePageHeader() {
        homePage.verifyPageHeader();
    }

    @When("I select the first Product")
    public void selectFirstProduct() {
        Product product = homePage.getProduct1();
        homePage.findProduct(product);
        homePage.clickProduct(product);
    }

    @When("I select the second Product")
    public void selectSecondProduct() {
        Product product = homePage.getProduct2();
        homePage.findProduct(product);
        homePage.clickProduct(product);
    }

    @When("I select the third Product")
    public void selectThirdProduct() {
        Product product = homePage.getProduct3();
        homePage.findProduct(product);
        homePage.clickProduct(product);
    }

    @Then("I return to the Home Page")
    public void returnToHomePage() {
        homePage.selectHomeButton();
        homePage.verifyPageHeader();

    }

    @Then("I go to the Cart Page")
    public void goToCartPage() {
        homePage.clickCartButton();
        new cartPage().verifyCartPage();
    }

    @And("I navigate to the Sign Up tab")
    public void navigateToSignUpTab() {
        homePage.clickSignUpButton();
        signUpPage.verifySignUpPopUp();
    }

}
