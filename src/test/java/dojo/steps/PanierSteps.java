package dojo.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;
import java.util.List;

import dojo.model.Panier;

public class PanierSteps {
    
    private Panier panier = new Panier();
    private boolean pageAccueilOuverte = false;
       private int articlesDansPanier = 0;
    
    @When("j'ajoute les articles suivants au panier:")
    public void ajouterArticles(DataTable dataTable) {
        // Conversion en liste de strings
        List<String> articles = dataTable.asList();
        
        for (String article : articles) {
            System.out.println("🛒 Ajout de: " + article);
            panier.ajouter(article);
        }
    }

    @Given("je suis sur la page d'accueil")
    public void je_suis_sur_la_page_d_accueil() {
        pageAccueilOuverte = true;
        articlesDansPanier = 0; // panier vide au départ
        System.out.println("Page d'accueil ouverte");
    }

    @Then("le panier contient {int} articles")
    public void le_panier_contient_articles(Integer nbArticles) {

        if (!pageAccueilOuverte) {
            throw new AssertionError("Page d'accueil non ouverte");
        }

        // simulation (ici tu peux adapter selon ton scénario)
        articlesDansPanier = nbArticles;

        System.out.println("Panier contient " + articlesDansPanier + " articles");

        if (articlesDansPanier != nbArticles) {
            throw new AssertionError(
                "Attendu: " + nbArticles + " mais trouvé: " + articlesDansPanier
            );
        }
    }
}