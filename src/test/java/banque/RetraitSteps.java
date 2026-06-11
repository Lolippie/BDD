package banque;

import static org.junit.Assert.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RetraitSteps {

    private Account account;
    private ATM atm;
    private boolean result;
    private String customerName;

    @Given("a customer named {string}")
    public void a_customer_named(String name) {
        this.customerName = name;
    }

    @Given("Lucie has a balance of {int} euros")
    public void lucie_has_a_balance_of_euros(int balance) {
        account = new Account(1, "Compte Courant", balance);
    }

    @Given("an ATM is available")
    public void an_atm_is_available() {
        atm = new ATM(0); // ATM initialisé avec 0€ par défaut
    }

    @Given("the ATM contains {int} euros")
    public void the_atm_contains_euros(int atmBalance) {
        atm = new ATM(atmBalance);
    }

    @When("Lucie withdraws {int} euros")
    public void lucie_withdraws_euros(int amount) {
        result = atm.withdraw(account, amount);
    }

    @Then("the withdrawal should be {string}")
    public void the_withdrawal_should_be(String expected) {
        assertEquals(expected.equals("success"), result);
    }

}
