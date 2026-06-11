package banque;

import java.util.HashMap;
import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;

public class CommonSteps {

    public static Map<Integer, Account> accounts = new HashMap<>();

    @Given("the following accounts exist")
    public void init(DataTable table) {

        accounts.clear();

        for (Map<String, String> row : table.asMaps()) {

            int id = Integer.parseInt(row.get("id"));
            String type = row.get("type");
            int balance = Integer.parseInt(row.get("balance"));

            accounts.put(id, new Account(id, type, balance));
        }
    }
}