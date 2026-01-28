package org.ui.stepDefinations;
import io.cucumber.java.en.When;
import org.ui.pageObjects.homePage;

public class firstTest {

    @When("I Verify the Header of the Home Page")
    public void verifyHomePageHeader(){
        new homePage().verifyPageHeader();
    }
}
