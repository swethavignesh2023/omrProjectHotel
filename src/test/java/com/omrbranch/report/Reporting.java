package com.omrbranch.report;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.omrbranch.utility.BaseClass;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class Reporting {

	public static void generateJvmReport(String jsonFileReport) {

		// Report Folder Path
		File reportPath = new File(BaseClass.getProjectPath() + "\\target");

		// Project Name
		Configuration configuration = new Configuration(reportPath, "OMR Branch Cucumber Project");

		// Additional Report Information
		configuration.addClassifications("Platform Name", "Windows");
		configuration.addClassifications("Platform Version", "11");
		configuration.addClassifications("Browser Name", "Chrome");
		configuration.addClassifications("Browser Version", "136");
		configuration.addClassifications("Automation Tool", "Selenium");
		configuration.addClassifications("Framework", "Cucumber BDD");
		configuration.addClassifications("Build Tool", "Maven");
		configuration.addClassifications("Programming Language", "Java");
		configuration.addClassifications("Sprint", "Sprint-24");
		configuration.addClassifications("Executed By", "Velmurugan");

		// JSON File Path
		List<String> jsonFiles = new ArrayList<String>();
		jsonFiles.add(jsonFileReport);

		// Generate JVM Report
		ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, configuration);
		reportBuilder.generateReports();

	}
}

