package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.Assert;

//import org.junit.Assert;

import com.omrbranch.pagemanager.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;




public class TC002_ExploreHotelStep {
	PageObjectManager pom = new PageObjectManager();

	@When("User search hotel {string}, {string}, {string}, {string}, {string}, {string}, {string} and {string}")
	public void userSearchHotelAnd(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8) {
	   pom.getExploreHotelPage().searchHotelWithFeild(string, string2, string3, string4, string5, string6, string7, string8);
	   pom.getExploreHotelPage().clickSearchHotel();
	}
	@Then("User should verify after search hotel success message {string}")
	public void userShouldVerifyAfterSearchHotelSuccessMessage(String expSelectHotel) {
	    String actSelectHotel = pom.getSelectHotelPage().hotelSuccess();
	    Assert.assertEquals("verify message", expSelectHotel, actSelectHotel);
	}
	//Scenario2
	@When("User search hotel {string}, {string}, {string}, {string}, {string} and {string}")
	public void userSearchHotelAnd(String string, String string2, String string3, String string4, String string5, String string6) {
	    pom.getExploreHotelPage().searchWithMandatoryFeild(string, string2, string3, string4, string5, string6);
	    pom.getExploreHotelPage().clickSearchHotel();
	}
	
	@Then("User click Search button")
	public void userClickSearchButton() {
	    pom.getExploreHotelPage().clickSearchHotel();
	}
	@Then("User should verify after search hotel error message {string}, {string}, {string}, {string}, {string} and {string}")
	public void userShouldVerifyAfterSearchHotelErrorMessageAnd(String expstate, String expcity, String expcheckin, String expcheckout, String expnoofroom, String expnoofadults) {
	    String[] actError = pom.getExploreHotelPage().getInavlidstate();
	    String[] expError= {expstate,expcity,expcheckin,expcheckout,expnoofroom,expnoofadults};
	    System.out.println(Arrays.toString(actError));
	    Assert.assertEquals( "verify Error msg",expError, actError);
	    
	}

	@When("User click sort from low to high")
	public void userClickSortFromLowToHigh() {
	    pom.getSelectHotelPage().lowToHigh();
	}
	@Then("User should verify after sorting that prices are listed from low to high")
	public void userShouldVerifyAfterSortingThatPricesAreListedFromLowToHigh() {
		List<Integer> actPrices = pom.getSelectHotelPage().getAllPrices();
		   List<Integer> expPrices = new ArrayList<>(actPrices);
		   Collections.sort(expPrices);
		   Assert.assertEquals(actPrices,expPrices);

	}
	
	@When("User click sort from descending order")
	public void userClickSortFromDescendingOrder() {
	//	pom.getSelectHotelPage().highToLow();
	}
	
	@Then("User should verify after sorting that names are listed in descending order")
	public void userShouldVerifyAfterSortingThatNamesAreListedInDescendingOrder() {
	    
	}
	
	@When("User click Suite room type")
	public void userClickSuiteRoomType() {
	   
	}
	@Then("User should verify after filtering that Suite room type is listed")
	public void userShouldVerifyAfterFilteringThatSuiteRoomTypeIsListed() {
	   
	}
	
	@Then("User should verify the header contains {string}")
	public void userShouldVerifyTheHeaderContains(String expmsg) {
	    String actMsg = pom.getSelectHotelPage().getRoomtypefromHeader();
	    Assert.assertEquals("Verify Room type", expmsg, actMsg);
	}

}
