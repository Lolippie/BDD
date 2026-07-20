package dojo.steps;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class UtilisateurSteps {
    
 private Set<String> database = new HashSet<>();
    private List<String> response;

    @Given("la base de données est vide")
    public void la_base_de_données_est_vide() {
        database.clear();
        System.out.println("Base de données vidée");
    }

    @When("je crée un utilisateur {string}")
    public void je_crée_un_utilisateur(String username) {
        database.add(username);
        System.out.println("Utilisateur créé : " + username);
    }

    @Then("l'utilisateur {string} existe dans la base")
    public void l_utilisateur_existe_dans_la_base(String username) {

        if (!database.contains(username)) {
            throw new AssertionError("Utilisateur absent : " + username);
        }

        System.out.println("Utilisateur trouvé : " + username);
    }

@When("j'appelle l'API GET \\/users")
    public void j_appelle_l_api_get_users() {
        // simulation d'une réponse API
        response = Arrays.asList("Alice", "Bob", "Charlie");
        System.out.println("API appelée : /users");
    }

    @Then("je reçois une liste d'utilisateurs")
    public void je_reçois_une_liste_d_utilisateurs() {

        if (response == null || response.isEmpty()) {
            throw new AssertionError("La liste d'utilisateurs est vide");
        }

        System.out.println("Utilisateurs reçus : " + response);
    }
}
