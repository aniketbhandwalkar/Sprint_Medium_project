package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.SupportPortalPage;
import utils.DriverManager;

import java.util.Map;

public class SupportTicketSteps {

    private final SupportPortalPage portalPage =
            new SupportPortalPage(DriverManager.getDriver());

    @Given("the user navigates to the DemoQA WebTables page")
    public void navigateToWebTablesPage() {
        portalPage.navigateTo();
    }

    @When("the user clicks the Add button")
    public void clickAddButton() {
        portalPage.clickAddButton();
    }

    @And("the user fills in the ticket form with the following details:")
    public void fillTicketForm(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        portalPage.fillTicketForm(
            data.get("firstName"),
            data.get("lastName"),
            data.get("email"),
            data.get("age"),        // Priority
            data.get("department"), // Category
            data.get("salary")      // Ticket ID
        );
    }

    @And("the user submits the form")
    public void submitForm() {
        portalPage.submitForm();
    }

    @Then("the ticket should appear in the WebTable with email {string}")
    public void verifyTicketPresent(String email) {
        Assert.assertTrue(
            portalPage.isTicketPresentByEmail(email),
            "Expected ticket with email '" + email + "' was not found in the table."
        );
    }

    @Then("the form should remain open indicating a validation error")
    public void verifyFormRemainsOpen() {
        Assert.assertTrue(
            portalPage.isFormStillOpen(),
            "Expected the form to remain open due to validation failure, but it closed."
        );
    }
}
