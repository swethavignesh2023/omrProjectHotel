package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.utility.BaseClass;

public class ExploreHotelPage extends BaseClass {
	public ExploreHotelPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[contains(text(),'Welcome swetha')]")
	private WebElement txtwelcome;	
	@FindBy(xpath = "//h5[text()='Explore Hotels']")
	private WebElement txtHotel;	
	@FindBy(id="state")
	private WebElement txtstate;	
	@FindBy(id = "city")
	private WebElement txtcity;
	@FindBy(id = "room_type")
	private WebElement txtRoomType;
	@FindBy(name = "check_in")
	private WebElement calcheckIn;
	@FindBy(name = "check_out")
	private WebElement calcheckOut;
	@FindBy(name = "no_rooms")
	private WebElement noofrooms;
	@FindBy(id="no_adults")
	private WebElement noOfadults;
	@FindBy(id="no_child")
	private WebElement noOfchild;
	@FindBy(id = "searchBtn")
	private WebElement btnsearch;
	@FindBy(id="invalid-state")
	private WebElement txtSelectState;
	@FindBy(id="invalid-city")
	private WebElement txtSelectcity;
	@FindBy(id="invalid-check_in")
	private WebElement txtcheckIN;
	@FindBy(id="invalid-check_out")
	private WebElement txtcheckOut;
	@FindBy(id="invalid-no_rooms")
	private WebElement txtnoOfRooms;
	@FindBy(id="invalid-no_adults")
	private WebElement txtnoOfAdults;
	
	public WebElement getTxtwelcome() {
		return txtwelcome;
	}
	public WebElement getTxtHotel() {
		return txtHotel;
	}
	public WebElement getState() {
		return txtstate;
	}
	public WebElement getCity() {
		return txtcity;
	}
	public WebElement getRoomType() {
		return txtRoomType;
	}
	public WebElement getCheckIn() {
		return calcheckIn;
	}
	public WebElement getCheckOut() {
		return calcheckOut;
	}
	public WebElement getNoofrooms() {
		return noofrooms;
	}
	public WebElement getNoOfadults() {
		return noOfadults;
	}	
	public WebElement getNoOfchild() {
		return noOfchild;
	}
	public WebElement getBtnsearch() {
		return btnsearch;
	}
	public WebElement getTxtSelectState() {
		return txtSelectState;
	}
	public WebElement getTxtSelectcity() {
		return txtSelectcity;
	}
	public WebElement getTxtcheckIN() {
		return txtcheckIN;
	}
	public WebElement getTxtcheckOut() {
		return txtcheckOut;
	}
	public WebElement getTxtnoOfRooms() {
		return txtnoOfRooms;
	}
	public WebElement getTxtnoOfAdults() {
		return txtnoOfAdults;
	}

	public String getLoginMessageText() {
		String txtLoginMessage = getTextElement(txtwelcome);
		System.out.println(txtLoginMessage);
		return txtLoginMessage;
		
		
	}
	public void searchHotelWithFeild(String state, String city, String RoomType, String CheckIn, String checkOut, String noOfrooms, String noOfAdults, String noOfChild) {
		selectOptionByText(txtstate, state);
		selectOptionByText(txtcity, city);
		selectOptionByValue(txtRoomType, RoomType);
		sendKeysElementJS(calcheckIn, CheckIn);
		sendKeysElementJS(calcheckOut, checkOut);
		selectOptionByValue(noofrooms, noOfrooms);
		selectOptionByValue(noOfadults, noOfAdults);
		sendKeysElement(noOfchild, noOfChild);
		
	}
	public void clickSearchHotel() {
		switchframe();
		jsclick(btnsearch);
		defaultframe();
	}
	public void searchWithMandatoryFeild(String state, String city, String CheckIn, String checkOut, String noOfrooms, String noOfAdults) {
		selectOptionByText(txtstate, state);
		selectOptionByText(txtcity, city);
		sendKeysElementJS(calcheckIn, CheckIn);
		sendKeysElementJS(calcheckOut, checkOut);
		selectOptionByValue(noofrooms, noOfrooms);
		selectOptionByValue(noOfadults, noOfAdults);
	}
	public String[] getInavlidstate() {
		 String state = getTextElement(txtSelectState);
		String city = getTextElement(txtSelectcity);
		String checkin = getTextElement(txtcheckIN);
		String checkout = getTextElement(txtcheckOut);
		String noofrooms = getTextElement(txtnoOfRooms);
		String noofadults = getTextElement(txtnoOfAdults);
		return new String[] {state,city,checkin,checkout,noofrooms,noofadults};
	}


}
