import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class GenerateReport {

    public static void main(String[] args) {

        File reportOutputDirectory = new File("target");

        List<String> jsonFiles = new ArrayList<>();
        jsonFiles.add("target/site/cucumber.json");

        String projectName = "MonProjetCucumber";

        Configuration configuration = new Configuration(reportOutputDirectory, projectName);

        configuration.setBuildNumber("1");

        // Optionnel
        configuration.addClassifications("Platform", System.getProperty("os.name"));
        configuration.addClassifications("Java", System.getProperty("java.version"));

        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, configuration);
        reportBuilder.generateReports();
    }
}