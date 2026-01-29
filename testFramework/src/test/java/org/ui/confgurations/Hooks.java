package org.ui.confgurations;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.github.cdimascio.dotenv.Dotenv;


public class Hooks extends Base {

    @Before
    public static void beforeAllTest() {
        dotenv = Dotenv.configure().ignoreIfMissing().load();
        initialiseChromeDriver();
        webDriver().get(dotenv.get("BASE_URL"));
    }

    // @After
    public static void afterAllTest() {
        quitDriver();
    }
}
