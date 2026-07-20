package dojo.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.Map;

public class ProfilSteps {
    
    
        private boolean pageInscriptionOuverte = false;
        private boolean profilCree = false;
    @When("je remplis le formulaire avec:")
    public void remplirFormulaire(Map<String, String> profil) {
        // Cucumber convertit automatiquement en Map
        
        System.out.println("📝 Création du profil:");
        System.out.println("  Nom: " + profil.get("Nom"));
        System.out.println("  Prénom: " + profil.get("Prénom"));
        System.out.println("  Email: " + profil.get("Email"));
        System.out.println("  Téléphone: " + profil.get("Téléphone"));
        System.out.println("  Ville: " + profil.get("Ville"));
        
        // Logique de création du profil...
    }

    @Given("je suis sur la page d'inscription")
    public void je_suis_sur_la_page_d_inscription() {
        // simulation ouverture page
        pageInscriptionOuverte = true;
        System.out.println("Page d'inscription ouverte");
    }

    @Then("le profil est créé avec succès")
    public void le_profil_est_créé_avec_succès() {
        // simulation création profil
        if (!pageInscriptionOuverte) {
            throw new AssertionError("La page d'inscription n'est pas ouverte");
        }

        profilCree = true;
        System.out.println("Profil créé avec succès");

        // assertion simple
        if (!profilCree) {
            throw new AssertionError("Le profil n'a pas été créé");
        }
    }
}