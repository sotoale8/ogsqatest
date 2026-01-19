package stepDefinition;

import browser.BrowserManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HtmlFierceMarketing {

    public BrowserManager browserManager;


    public HtmlFierceMarketing(BrowserManager browserManager){
        this.browserManager=browserManager;
    }

    @Given("I open Fierce HTML email")
    public void i_open_fierce_html_email(){
        browserManager.page.navigate("https://fd-rapp-cdn-fzgxcpehc0ccdxeu.a02.azurefd.net/email/qa-test/index.html");

    }
    @When("I obtain the all text of tcbanner section")
    public void iObtainTheAllTextOfTcbannerSection() {
     Locator element  = browserManager.page.locator("//td[@class='tcbanner-content-wrapper']");
     String backgroundColor = (String) element.evaluate("element => window.getComputedStyle(element).backgroundColor");

     //We can check the background RGB color of the element

    }
    @Then("I validate the text content")
    public void iValidateTheTextContent() {
        //Validate the title
        assertThat(browserManager.page.locator("//td[@class='tcbanner-intro-copy-wrapper']//p[1]")).hasText("Your FierceShield™1 Maintenance Plan");

        //Validate Starts Date
        assertThat(browserManager.page.locator(":text(\"Starts: 1/1/2020\")")).isVisible();

        //Validate Ends Date
        assertThat(browserManager.page.getByText("Ends: 12/31/2021")).isVisible();

        //Validate VIN Code
        assertThat(browserManager.page.getByText("VIN: JTMEB5FV5MD005055")).isVisible();
        //Validate complementary text
        assertThat(browserManager.page.getByText("For scheduled maintenance, expiration is two years or 25,000 miles, whichever comes first.")).isVisible();


    }


}
