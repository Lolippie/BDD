package dojo.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class DatabaseHooks {
    
    private DatabaseConnection dbConnection;
    
    @Before
    public void setupDatabase(Scenario scenario) {
        System.out.println("🔧 Setup: Connexion à la base de données");
        System.out.println("📝 Scénario: " + scenario.getName());
        
        dbConnection = new DatabaseConnection();
        dbConnection.connect();
        dbConnection.cleanDatabase();
    }
    
    @After
    public void teardownDatabase(Scenario scenario) {
        System.out.println("🧹 Teardown: Nettoyage de la base de données");
        System.out.println("✅ Statut: " + scenario.getStatus());
        
        if (dbConnection != null) {
            dbConnection.cleanDatabase();
            dbConnection.disconnect();
        }
    }
}