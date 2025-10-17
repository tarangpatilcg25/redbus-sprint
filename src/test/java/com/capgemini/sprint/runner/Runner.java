package com.capgemini.sprint.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(glue = { "com.capgemini.sprint.stepDefinition", "com.capgemini.sprint.hooks" }, features = {
		"src/test/resources/features" }, plugin = { "pretty", "html:target/cucumber-reports/cucumber-html-report.html",
				"json:target/cucumber-reports/cucumber.json" }, monochrome = true)
public class Runner {
}
