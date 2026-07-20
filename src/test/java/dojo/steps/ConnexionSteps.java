package dojo.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ConnexionSteps {

    private String email;
    private String motDePasse;
    private String pageCourante;
    private String message;
    private int dureeSession;

    @Given("je suis sur la page de connexion")
    public void je_suis_sur_la_page_de_connexion() {
        pageCourante = "Connexion";
        System.out.println("Ouverture de la page de connexion");
    }

    @When("je saisis {string} comme email")
    public void je_saisis_comme_email(String email) {
        this.email = email;
        System.out.println("Email : " + email);
    }

    @When("je saisis {string} comme mot de passe")
    public void je_saisis_comme_mot_de_passe(String motDePasse) {
        this.motDePasse = motDePasse;
        System.out.println("Mot de passe saisi");
    }

    @When("je clique sur {string}")
    public void je_clique_sur(String bouton) {
        System.out.println("Clic sur : " + bouton);

        if ("alice@example.com".equals(email)
                && "Pass123!".equals(motDePasse)) {

            pageCourante = "Tableau de bord";
            message = "Bienvenue Alice";
            dureeSession = 30;

        } else {

            pageCourante = "Connexion";
            message = "Identifiants incorrects";
        }
    }

    @Then("je suis redirigé vers le tableau de bord")
    public void je_suis_redirigé_vers_le_tableau_de_bord() {
        assertEquals("Tableau de bord", pageCourante);
    }

    @Then("je vois le message {string}")
    public void je_vois_le_message(String messageAttendu) {
        assertEquals(messageAttendu, message);
    }

    @Then("ma session est active pour {int} minutes")
    public void ma_session_est_active_pour_minutes(Integer dureeAttendue) {
        assertEquals(dureeAttendue.intValue(), dureeSession);
    }

    @Then("je reste sur la page de connexion")
    public void je_reste_sur_la_page_de_connexion() {
        assertEquals("Connexion", pageCourante);
    }

    @Then("je vois le message d'erreur {string}")
    public void je_vois_le_message_d_erreur(String messageErreur) {
        assertEquals(messageErreur, message);
    }
}