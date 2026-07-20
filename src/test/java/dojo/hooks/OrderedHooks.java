
package dojo.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class OrderedHooks {
    
    @Before(order = 1)
    public void setupFirst() {
        System.out.println("1️⃣ Premier hook - Configuration globale");
    }
    
    @Before(order = 2)
    public void setupSecond() {
        System.out.println("2️⃣ Deuxième hook - Configuration spécifique");
    }
    
    @After(order = 2)
    public void teardownFirst() {
        System.out.println("2️⃣ Premier teardown - Nettoyage spécifique");
    }
    
    @After(order = 1)
    public void teardownLast() {
        System.out.println("1️⃣ Dernier teardown - Nettoyage global");
    }
}