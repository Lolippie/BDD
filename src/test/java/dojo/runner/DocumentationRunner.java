package dojo.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/dojo",
    glue = {"edu.one.dojo.steps", "edu.one.dojo.hooks"},
    plugin = {
        "pretty",
        "html:target/documentation/cucumber-html-report.html",
        "json:target/cucumber.json",
        "junit:target/cucumber.xml",
        "timeline:target/documentation/timeline"
    },
    monochrome = true,
    publish = true
)
public class DocumentationRunner {
}