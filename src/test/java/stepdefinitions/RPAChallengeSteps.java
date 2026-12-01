

package stepdefinitions;

import java.util.List;
import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.RPAChallengePage;
import utilities.DriverFactory;



public class RPAChallengeSteps {
	RPAChallengePage page =
            new RPAChallengePage(DriverFactory.getDriver());
	
    @Given("User navigates to the RPA Challenge application")
    public void user_navigates_to_the_rpa_challenge_application() {
         System.out.println("Driver started...");
    	 DriverFactory.getDriver().get("https://rpachallenge.com");
     
    }

    @When("User starts the challenge")
    public void user_starts_the_challenge() {

        // Click Start button
    }

    @When("User fills the form with:")
    public void user_fills_the_form_with(DataTable dataTable) {

        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

        Map<String, String> row = data.get(0);

        String firstName = row.get("FirstName");
        String lastName = row.get("LastName");
        String companyName = row.get("CompanyName");
        String roleInCompany = row.get("RoleInCompany");
        String address = row.get("Address");
        String email = row.get("Email");
        String phoneNumber = row.get("PhoneNumber");
/*
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Company Name: " + companyName);
        System.out.println("Role In Company: " + roleInCompany);
        System.out.println("Address: " + address);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phoneNumber);
*/
        // Call page object methods here
        page.enterFirstName(row.get("FirstName"));
        page.enterLastName(row.get("LastName"));
        page.enterCompanyName(row.get("CompanyName"));
        page.enterRoleInCompany(row.get("RoleInCompany"));
        page.enterAddress(row.get("Address"));
        page.enterEmail(row.get("Email"));
        page.enterPhoneNumber(row.get("PhoneNumber"));
    }

    @When("User submits the form")
    public void user_submits_the_form() {

        // Click Submit button
    	page.clickSubmitButton();
    }

    @Then("The next record should be displayed")
    public void the_next_record_should_be_displayed() {

        // Verify next form loads
    }
}