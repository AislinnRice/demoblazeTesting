package org.ui.pageObjects;

import dev.failsafe.internal.util.Assert;
import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.ui.confgurations.Base;
import org.ui.objects.User;
import org.ui.utilities.alerts;
import org.ui.utilities.helpfullUtilites;

@Getter
public class signUpPage extends Base {
    User currentUser;
    By singUpPopUp = By.id("signInModalLabel");
    By signUpButton = By.cssSelector("button[onclick='register()']");
    By userNameField = By.id("sign-username");
    By passwordField = By.id("sign-password");
    String username;
    String password;
    helpfullUtilites helpfullUtilites = new helpfullUtilites();
    alerts alerts = new alerts();

    public void verifySignUpPopUp() {
        fluentWait().until(ExpectedConditions.visibilityOfElementLocated(singUpPopUp));
        Assert.isTrue(webDriver().findElement(singUpPopUp).getText().contains("Sign up"), "Sign up pop up is not displayed");
    }

    public void clickSignUpButton() {
        fluentWait().until(ExpectedConditions.elementToBeClickable(signUpButton)).click();
    }

    private void enterNewUsername(String username) {
        webDriver().findElement(userNameField).sendKeys(username);
    }

    private void enterNewPassword(String password) {
        webDriver().findElement(passwordField).sendKeys(password);
    }

    public User createNewUser() {
        String password = org.ui.utilities.helpfullUtilites.generateRandomString(10);
        String username = "NewUser" + org.ui.utilities.helpfullUtilites.generateRandomString(5);
        return new User(username, password);
    }

    public void signUpANewUser(User currentUser) {
        enterNewUsername(currentUser.getUsername());
        enterNewPassword(currentUser.getPassword());
        clickSignUpButton();
    }

    public void verifySignUpSuccessfulMessage() {
        alerts.verifyAlert("Sign up successful.");
        alerts.acceptAlert();
    }


}
