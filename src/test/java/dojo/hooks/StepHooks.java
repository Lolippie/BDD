package dojo.hooks;

import io.cucumber.java.AfterStep;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;

public class StepHooks {
    
    @BeforeStep
    public void beforeEachStep(Scenario scenario) {
        System.out.println("⏩ Avant step dans: " + scenario.getName());
    }
    
    @AfterStep
    public void afterEachStep(Scenario scenario) {
        System.out.println("✓ Après step dans: " + scenario.getName());
        
        // Exemple: Attendre un peu entre chaque step
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}