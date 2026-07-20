package dojo.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverHooks {
    
    private static WebDriver driver;
    
    @Before("@web")
    public void setupWebDriver() {
        System.out.println("🌐 Setup: Lancement du navigateur");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    
    @After("@web")
    public void teardownWebDriver(Scenario scenario) {
        // Capture d'écran en cas d'échec
        if (scenario.isFailed()) {
            System.out.println("📸 Capture d'écran de l'échec");
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Screenshot échec");
        }
        
        System.out.println("🔚 Teardown: Fermeture du navigateur");
        if (driver != null) {
            driver.quit();
        }
    }
    
    public static WebDriver getDriver() {
        return driver;
    }
}