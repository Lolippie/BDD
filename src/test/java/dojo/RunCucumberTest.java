package dojo;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/dojo",
    glue = {"dojo.steps", "dojo.hooks", "banque"},
    monochrome = true,
    plugin = {
        "pretty",
        "html:target/site/cucumber.html",
        "json:target/cucumber.json",
        "junit:target/cucumber.xml"
    }
)
public class RunCucumberTest {
}
