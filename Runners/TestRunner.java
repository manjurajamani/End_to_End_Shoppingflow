package Runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

    @CucumberOptions(
            features = "src/test/resources",
            glue = "BDD_Cucumber/Step_definition",
            plugin = {"pretty"}
    )
    public class TestRunner extends AbstractTestNGCucumberTests {
    }
