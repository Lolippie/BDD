package banque;

import static org.junit.Assert.assertEquals;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class VirementSteps {

    private TransferService transferService = new TransferService();
    private boolean transferResult;


    @When("account {int} transfers {int} euros to account {int} with a fee of {int} euros")
    public void transfer(int senderId, int amount, int receiverId, int fee) {

        Account sender = CommonSteps.accounts.get(senderId);
        Account receiver = CommonSteps.accounts.get(receiverId);

        transferResult = transferService.transfer(sender, receiver, amount, fee);
    }

    @Then("the transfer should be {string}")
    public void transfer_should_be(String expected) {

        boolean expectedResult = expected.equals("success");
        assertEquals(expectedResult, transferResult);
    }

    @Then("account {int} should have {int} euros")
    public void account_should_have(int id, int expectedBalance) {

    Account account = CommonSteps.accounts.get(id);

        assertEquals(expectedBalance, account.getBalance());
    }
}