package dojo.steps;

import static org.junit.Assert.assertEquals;

import dojo.Order;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CocktailSteps {

    private Order order;

@Given("Romeo who wants to buy a drink")
public void romeo_who_wants_to_buy_a_drink() {
    order = new Order();
    order.declareOwner("Romeo");
}
    @When("an order is declared for {string}")
    public void an_order_is_declared_for_Juliette(String juliette) {
        order.declareTarget(juliette);
    }

@Then("there is {int} cocktails in the order")
public void there_is_cocktails_in_the_order(Integer nbCocktails) {
    assertEquals(nbCocktails.intValue(), order.getCocktails().size());
}

    @When("a message saying {string} is added")
    public void a_message_saying_is_added(String something) {
        order.withMessage(something);
    }

    @Then("the ticket must say {string}")
    public void the_ticket_must_say(String somethingElse) {
        assertEquals(somethingElse, order.getTicketMessage());
    }
}