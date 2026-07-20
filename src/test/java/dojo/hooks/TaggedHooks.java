
package dojo.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class TaggedHooks {
    
    @Before("@database")
    public void setupDatabase() {
        System.out.println("🗄️ Setup: Initialisation de la base de données");
        // Code de connexion à la base
    }
    
    @After("@database and @cleanup")
    public void cleanupDatabase() {
        System.out.println("🧹 Cleanup: Nettoyage complet de la base");
        // Code de nettoyage approfondi
    }
    
    @Before("@api")
    public void setupApiClient() {
        System.out.println("🌐 Setup: Configuration du client API");
        // Code d'initialisation du client API
    }
    
    @After("@api")
    public void teardownApiClient() {
        System.out.println("🔌 Teardown: Fermeture du client API");
        // Code de fermeture des connexions
    }
}