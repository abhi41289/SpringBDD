package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasItem;

public class GetEmployeesSteps {

    @LocalServerPort
    private int port;

    private Response lastResponse;

    @Given("user hits the GET {string} endpoint")
    public void userHitsTheGetEndpoint(String endpoint) {
        lastResponse = given().port(port).accept(ContentType.JSON).when().get(endpoint);
    }

    @When("user adds an employee with id {int} and name {string}")
    public void userAddsAnEmployee(int id, String name) {
        String body = String.format(
                "{\"id\":%d,\"name\":\"%s\",\"email\":\"%s@test.com\",\"phone\":11111,"
                        + "\"address\":{\"street\":\"Road 1\",\"city\":\"Hyderabad\",\"country\":\"India\"}}",
                id, name, name.toLowerCase());
        lastResponse = given().port(port).contentType(ContentType.JSON).body(body)
                .when().post("/AddEmployee");
    }

    @Then("the response status should be {int}")
    public void theResponseStatusShouldBe(int status) {
        assertThat(lastResponse.statusCode(), equalTo(status));
    }

    @Then("user should be able to see the complete list of employees")
    public void userShouldSeeTheCompleteListOfEmployees() {
        assertThat(lastResponse.statusCode(), equalTo(200));
        assertThat(lastResponse.jsonPath().getList("$").size(), greaterThanOrEqualTo(2));
    }

    @Then("the employee name should be {string}")
    public void theEmployeeNameShouldBe(String name) {
        assertThat(lastResponse.jsonPath().getString("name"), equalTo(name));
    }

    @Then("the employee list should contain {string}")
    public void theEmployeeListShouldContain(String name) {
        assertThat(lastResponse.jsonPath().getList("name"), hasItem(name));
    }
}
