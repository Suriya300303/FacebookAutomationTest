package org.StepDefinition;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class JvmReport {
	
		public  static void report(String Json) {
			File f = new File("C:\\Users\\Suriya16\\eclipse-workspace\\Cucumber\\JVMReport");
		
		Configuration c = new Configuration(f, "Facebook");
		
		c.addClassifications("Windows", "Windows 10");
		c.addClassifications("Sprint", "3weeks");
		c.addClassifications("Framework", "Cucumber");
		
		List<String> l = new ArrayList<>();
		l.add(Json);
		
		ReportBuilder r = new ReportBuilder(l, c);
		r.generateReports();
		
		
		
		
		}
}
