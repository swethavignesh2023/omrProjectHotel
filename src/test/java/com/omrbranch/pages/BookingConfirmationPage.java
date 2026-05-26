package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BookingConfirmationPage {
	@FindBy(xpath="//h2[contains(text(),' Booking is Confirmed ')]")
	private WebElement txtBookingConfirmed;
	@FindBy(xpath="//strong[contains(text(),'#')]")
	private WebElement txtOrderId;
	@FindBy(xpath="//button[text()='My Booking']")
	private WebElement btnMyBooking;
	
	public WebElement getTxtBookingConfirmed() {
		return txtBookingConfirmed;
	}
	public WebElement getTxtOrderId() {
		return txtOrderId;
	}
	public WebElement getBtnMyBooking() {
		return btnMyBooking;
	}

}
