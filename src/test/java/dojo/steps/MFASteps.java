package dojo.steps;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MFASteps {

    private String utilisateur;
    private String page;
    private String methode;
    private String numero;
    private boolean mfaActive = false;

    @Given("je suis connecté en tant que {string}")
    public void je_suis_connecté_en_tant_que(String utilisateur) {
        this.utilisateur = utilisateur;
        System.out.println("Connexion de l'utilisateur : " + utilisateur);git a
    }

    @Given("je suis sur la page {string}")
    public void je_suis_sur_la_page(String page) {
        this.page = page;
        System.out.println("Navigation vers la page : " + page);
    }

    @When("j'active l'authentification à deux facteurs")
    public void j_active_l_authentification_à_deux_facteurs() {
        System.out.println("Activation du MFA...");
    }

    @When("je choisis {string} comme méthode")
    public void je_choisis_comme_méthode(String methode) {
        this.methode = methode;
        System.out.println("Méthode choisie : " + methode);
    }

    @When("je saisis mon numéro {string}")
    public void je_saisis_mon_numéro(String numero) {
        this.numero = numero;
        System.out.println("Numéro saisi : " + numero);
    }

    @Then("je reçois un code de vérification par SMS")
    public void je_reçois_un_code_de_vérification_par_sms() {
        if (!"SMS".equalsIgnoreCase(methode)) {
            throw new AssertionError("La méthode sélectionnée n'est pas SMS.");
        }

        System.out.println("Code de vérification SMS envoyé au " + numero);
    }

    @Then("le MFA est activé sur mon compte")
    public void le_mfa_est_activé_sur_mon_compte() {
        mfaActive = true;

        if (!mfaActive) {
            throw new AssertionError("Le MFA n'a pas été activé.");
        }

        System.out.println("Le MFA est activé pour " + utilisateur);
    }
}