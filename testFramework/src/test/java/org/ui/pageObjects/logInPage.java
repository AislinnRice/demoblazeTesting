package org.ui.pageObjects;

import dev.failsafe.internal.util.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.ui.confgurations.Base;
import org.ui.objects.User;
import org.ui.utilities.alerts;

public class logInPage extends Base {
    By loginButton = By.cssSelector("button[onclick='logIn()']");
    By loginPopUp = By.id("logInModalLabel");
    By userNameField = By.id("loginusername");
    By passwordField = By.id("loginpassword");
    alerts alerts = new alerts();

    public void logIn(User user) {
        enterNewUsername(user.getUsername());
        enterNewPassword(user.getPassword());
        clickLogInButton();
    }

    public void verifyLoginPopUp() {
        fluentWait().until(ExpectedConditions.visibilityOfElementLocated(loginPopUp));
        Assert.isTrue(webDriver().findElement(loginPopUp).getText().contains("Log in"), "Sign up pop up is not displayed");
    }

    public void enterNewUsername(String username) {
        webDriver().findElement(userNameField).sendKeys(username);
    }

    public void enterNewPassword(String password) {
        webDriver().findElement(passwordField).sendKeys(password);
    }

    public void clickLogInButton() {
        fluentWait().until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

}


