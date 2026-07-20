package dojo.steps;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import dojo.model.Produit;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProduitSteps {
    
    private boolean isAdmin = false;
    private List<String> produits = new ArrayList<>();

    @When("je crée les produits suivants:")
    public void creerProduits(DataTable dataTable) {
        produits.clear();

        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String nom = row.get("nom");
            double prix = Double.parseDouble(row.get("prix"));
            int stock = Integer.parseInt(row.get("stock"));

            Produit produit = new Produit(nom, prix, stock);
            produits.add(produit.getNom());
            System.out.println("✅ Produit créé: " + produit);
        }
    }

    @Given("je suis administrateur")
    public void je_suis_administrateur() {
        isAdmin = true;
        System.out.println("Utilisateur connecté en tant qu'admin");

        // simulation de création automatique de produits
        produits.clear();
        produits.add("Produit 1");
        produits.add("Produit 2");
        produits.add("Produit 3");
    }

    @Then("{int} produits sont créés")
    public void produits_sont_créés(Integer nbProduits) {

        if (!isAdmin) {
            throw new AssertionError("Accès refusé : utilisateur non admin");
        }

        if (produits.size() != nbProduits) {
            throw new AssertionError(
                "Attendu: " + nbProduits + " produits, mais trouvé: " + produits.size()
            );
        }

        System.out.println("Nombre de produits validé : " + produits.size());
    }
}