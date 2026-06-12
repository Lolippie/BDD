package banque;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
  features = "src/test/resources",
  monochrome = true,
  plugin = {
    "pretty",
    "html:target/site/cucumber.html",
    "json:target/site/cucumber.json"
  }
)
public class RunCucumberTest {
}
