package org.ui.utilities;

import dev.failsafe.internal.util.Assert;
import lombok.SneakyThrows;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.ui.confgurations.Base;


public class alerts extends Base {
    public void acceptAlert() {
        for (int i = 0; i < 2; i++) {
            try {
                fluentWait().until(ExpectedConditions.alertIsPresent());
                Alert alert = driver.switchTo().alert();
                alert.accept();
                i++;
                break;
            } catch (Exception e) {
                System.out.println("Alert not present");
            }

        }
    }

    @SneakyThrows
    public String getAlertTest() {
        fluentWait().until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        fluentWait().until(ExpectedConditions.alertIsPresent());
        return alert.getText();
    }

    public void verifyAlert(String expectedAlert) {
        Assert.isTrue(getAlertTest().equals(expectedAlert), "Alert text does not match");
    }
}
