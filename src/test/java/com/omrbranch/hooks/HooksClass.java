package com.omrbranch.hooks;


	import java.io.FileNotFoundException;
	import java.io.IOException;

	import com.omrbranch.utility.BaseClass;

	import io.cucumber.java.After;
	import io.cucumber.java.Before;
	import io.cucumber.java.Scenario;

	public class HooksClass extends BaseClass {

		@Before
		public void beforeScenario() throws FileNotFoundException, IOException {
			browserLaunch(getPropertyValue("browser"));
			enterApplicationUrl(getPropertyValue("url"));
			maximizeWindow();
			implicitWait();
		}

		@After
		public void afterScenario(Scenario scenario) {
			byte[] screenshot = screenshot();
			scenario.attach(screenshot, "image/png", "Every Scenario");
			closeAllWindows();
		}
	
}
