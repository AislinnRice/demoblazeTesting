package org.ui.confgurations;

import io.cucumber.java.Before;
import io.github.cdimascio.dotenv.Dotenv;


public class Hooks extends Base{

    @Before
    public static void beforeAllTest(){
        dotenv = Dotenv.configure().ignoreIfMissing().load();
        initialiseChromeDriver();
        System.out.println(dotenv.get("BASE_URL"));
        webDriver().get(dotenv.get("BASE_URL"));
    }

    public static void afterAllTest(){
        quitDriver();
    }
}
