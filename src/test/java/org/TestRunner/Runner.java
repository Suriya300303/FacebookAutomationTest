package org.TestRunner;

import org.StepDefinition.JvmReport;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Suriya16\\eclipse-workspace\\Cucumber\\src\\test\\resources\\",
glue = "org.StepDefinition",
monochrome = true, dryRun = false, strict = false,
plugin = {"html:HTML","junit:Junit\\junit.xml","json:JSON\\json.json"} )
public  class Runner {
	
	@AfterClass
	public static void report() {
		JvmReport.report("C:\\Users\\Suriya16\\eclipse-workspace\\Cucumber\\JSON\\json.json");
	}
		
}
