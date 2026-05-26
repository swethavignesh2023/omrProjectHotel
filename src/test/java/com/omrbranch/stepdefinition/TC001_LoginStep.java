package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.pagemanager.PageObjectManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class TC001_LoginStep {
	PageObjectManager pom = new PageObjectManager();
	
	@Given("User is on the OMR Branch hotel page")
	public void userIsOnTheOMRBranchHotelPage() {
	   
	}
	@When("User enters {string} and {string}")
	public void userEntersAnd(String userName, String password) {
	   pom.getLoginPage().login(userName, password);
	}
	@Then("User should verify success message after login {string}")
	public void userShouldVerifySuccessMessageAfterLogin(String expLoginMessage) {
	    String actLoginMessageText = pom.getExploreHotelPage().getLoginMessageText();
	
	    Assert.assertEquals("verify after login", expLoginMessage, actLoginMessageText);
	}

	@When("User enters {string} and {string} with enter key")
	public void userEntersAndWithEnterKey(String userName, String password) {
		pom.getLoginPage().loginwithEnter(userName, password);
	}
	
	@Then("User should verify error message after login {string}")
	public void userShouldVerifyErrorMessageAfterLogin(String expLoginErrorMessage) {
		String actLoginErrorMessage = pom.getLoginPage().getInvalidMessageText();
		
	    Assert.assertEquals("verify after login", actLoginErrorMessage, expLoginErrorMessage);
	}










}
