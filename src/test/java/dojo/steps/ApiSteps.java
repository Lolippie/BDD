
package dojo.steps;

import java.util.Map;

import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasKey;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.Assert.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static io.restassured.RestAssured.basePath;
import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.port;
import io.restassured.response.Response;

public class ApiSteps {
    
    private Response response;
    
    @Given("l'API est disponible")
    public void verifyApiAvailable() {
        baseURI = "https://jsonplaceholder.typicode.com";
        port = 443;
        basePath = "/";
        
        response = given()
            .when()
            .get("/users")
            .then()
            .statusCode(200)
            .extract().response();
        
        System.out.println("✅ API disponible");
    }
    
    @When("j'envoie une requête GET à {string}")
    public void sendGetRequest(String endpoint) {
        System.out.println("📤 GET " + endpoint);
        
        response = given()
            .when()
            .get(endpoint)
            .then()
            .extract().response();
        
        System.out.println("📥 Statut: " + response.getStatusCode());
    }
    
    @When("j'envoie une requête POST à {string} avec:")
    public void sendPostRequest(String endpoint, Map<String, String> body) {
        System.out.println("📤 POST " + endpoint);
        System.out.println("📝 Body: " + body);
        
        response = given()
            .contentType("application/json")
            .body(body)
            .when()
            .post(endpoint)
            .then()
            .extract().response();
        
        System.out.println("📥 Statut: " + response.getStatusCode());
    }
    
    @Then("le code de statut est {int}")
    public void verifyStatusCode(int expectedStatus) {
        int actualStatus = response.getStatusCode();
        assertEquals("Code de statut incorrect", expectedStatus, actualStatus);
    }
    
    @Then("la réponse contient une liste d'utilisateurs")
    public void verifyUsersList() {
        response.then()
            .body("$", hasSize(greaterThan(0)))
            .body("[0]", hasKey("id"))
            .body("[0]", hasKey("name"))
            .body("[0]", hasKey("email"));
    }
    
    @Then("la réponse contient l'utilisateur créé")
    public void verifyCreatedUser() {
        response.then()
            .body("name", notNullValue())
            .body("email", notNullValue());
    }
}