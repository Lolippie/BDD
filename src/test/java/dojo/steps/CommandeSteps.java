package dojo.steps;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CommandeSteps {

    private String client;
    private double total = 0;

    // Catalogue de prix unitaires (simule une base de données produits)
    private static final Map<String, Double> CATALOGUE = new HashMap<>();
    static {
        CATALOGUE.put("Pomme", 0.50);
        CATALOGUE.put("Banane", 1.50);
        CATALOGUE.put("Laptop", 999.0);
        CATALOGUE.put("Souris", 25.0);
    }

    @Given("je suis client {string}")
    public void je_suis_client(String nomClient) {
        client = nomClient;
        total = 0;
        System.out.println("Client connecté : " + client);
    }

    @When("je commande les articles suivants:")
    public void je_commande_les_articles_suivants(DataTable dataTable) {

        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);

        for (Map<String, String> row : rows) {
            String article = row.get("article");
            int quantite = Integer.parseInt(row.get("quantité"));

            Double prixUnitaire = CATALOGUE.get(article);
            if (prixUnitaire == null) {
                throw new IllegalArgumentException("Article inconnu dans le catalogue : " + article);
            }

            total += prixUnitaire * quantite;

            System.out.println("Ajout article : " + article + " x" + quantite
                    + " (" + prixUnitaire + "€/unité)");
        }
    }

    @Then("le total est de {double} euros")
    public void le_total_est_de_euros(Double expectedTotal) {

        double diff = Math.abs(total - expectedTotal);
        if (diff > 0.01) {
            throw new AssertionError(
                "Total attendu: " + expectedTotal + " mais trouvé: " + total
            );
        }

        System.out.println("Total validé : " + total + "€");
    }
}