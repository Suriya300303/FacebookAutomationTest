package org.StepDefinition;

import org.baceclass.help;

import cucumber.api.java.Before;

public class Hooks extends help{

		@Before(value = "@feature1",order = 1)
		public void Condition1() {
			System.out.println("browser launch");
		}
		
		@Before(order = 2)
		public void Condition2() {
			
			browserLaunch("chrome");
		}
		
		@Before(order = 3)
		public void Condition3() {
			System.out.println("after browser launch");
		}
		
		@Before(order = 4)
		public void Condition4() {
			
		}
		
		@Before(order = 8)
		public void Condition5() {
			System.out.println("close browser");
		}
}
