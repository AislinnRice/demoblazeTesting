package org.ui.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.ui.confgurations.Base;

public class homePage extends Base {
    By pageHeader = By.id("nava");


    public void verifyPageHeader() {
    WebElement header = webDriverWait().until(ExpectedConditions.visibilityOfElementLocated(pageHeader));
    System.out.println(header.getText());
    }
}
