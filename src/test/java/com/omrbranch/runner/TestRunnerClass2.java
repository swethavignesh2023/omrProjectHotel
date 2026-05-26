package com.omrbranch.runner;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import com.omrbranch.report.Reporting;
import com.omrbranch.utility.BaseClass;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;

@RunWith(Cucumber.class)
@CucumberOptions(
		tags = " @SearchHotel",
		dryRun = false,
		stepNotifications = false,
		publish = true,
		snippets = SnippetType.CAMELCASE,
		monochrome = true,
		plugin = {
				"pretty",
				"json:target/output.json",
				"html:target/CucumberReports.html"
		},
		glue = {
				"com.omrbranch.stepdefinition",
				"com.omrbranch.hooks"
		},
		features = "src/test/resources"
)
public class TestRunnerClass2 extends BaseClass {
	
	@AfterClass
	public static void afterClass() {
	    // JSON Report Path
		String jsonFilePath = getProjectPath() + "\\target\\output.json";
		// Generate JVM Report
		Reporting.generateJvmReport(jsonFilePath);
	}
}

