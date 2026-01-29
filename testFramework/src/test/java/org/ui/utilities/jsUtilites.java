package org.ui.utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.ui.confgurations.Base;

public class jsUtilites extends Base {

    public void scrollToBottom(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

    }

}
