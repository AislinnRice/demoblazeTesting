package org.ui.stepDefinations;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.ui.objects.User;
import org.ui.pageObjects.homePage;
import org.ui.pageObjects.logInPage;
import org.ui.pageObjects.signUpPage;
import org.ui.utilities.alerts;

public class signUpSteps {
    signUpPage signUpPage = new signUpPage();
    logInPage logInPage = new logInPage();
    homePage homePage = new homePage();
    User currentUser;

    @And("I create a new user account")
    public void enterNewUserNameAndPassword() {
        currentUser = signUpPage.createNewUser();
        signUpPage.signUpANewUser(currentUser);
    }

    @And("I select the Sign Up button")
    public void selectSignUpButton() {
        signUpPage.clickSignUpButton();
    }

    @Then("The message 'Sign up successful.' is displayed")
    public void verifySignUpSuccessfulMessage() {
        signUpPage.verifySignUpSuccessfulMessage();
    }

    @Then("I enter my login details for my new account")
    public void logIn() {
        logInPage.logIn(currentUser);

    }

    @And("I go to the login Page")
    public void navigateToLoginPage() {
        homePage.clickLoginButton();
        logInPage.verifyLoginPopUp();
    }

    @Then("the Welcome UserName message is displayed")
    public void verifyUserWelcome() {
        homePage.verifyUsersNameOnHomePage(currentUser);
    }

}
