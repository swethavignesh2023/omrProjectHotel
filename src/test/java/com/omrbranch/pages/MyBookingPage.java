package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyBookingPage {
	@FindBy(name="search")
	private WebElement txtSearch;
	@FindBy(xpath="//button[text()='Edit']")
    private WebElement btnEdit;
	@FindBy(name="check_in")
	private WebElement btnCheckin;
	@FindBy(xpath="//a[text()='23']")
	private WebElement calDate;
	@FindBy(xpath="//button[text()='Confirm']")
	private WebElement btnConfirm;
	@FindBy(xpath="//li[text()='Booking updated successfully']")
	private WebElement txtUpdated;
	@FindBy(name="search")
	private WebElement txtSearch1;
	@FindBy(xpath="//a[text()='Cancel']")
	private WebElement btnCancel;
	@FindBy(xpath="//li[text()='Your booking cancelled successfully']")
	private WebElement txtCancelledSuccesFully;
	@FindBy(xpath="(//button[text()='Cancelled'])[1]")
	private WebElement txtcancelled;
	
	public WebElement getTxtSearch() {
		return txtSearch;
	}
	public WebElement getBtnEdit() {
		return btnEdit;
	}
	public WebElement getBtnCheckin() {
		return btnCheckin;
	}
	public WebElement getCalDate() {
		return calDate;
	}
	public WebElement getBtnConfirm() {
		return btnConfirm;
	}
	public WebElement getTxtUpdated() {
		return txtUpdated;
	}
	public WebElement getTxtSearch1() {
		return txtSearch1;
	}
	public WebElement getBtnCancel() {
		return btnCancel;
	}
	public WebElement getTxtCancelledSuccesFully() {
		return txtCancelledSuccesFully;
	}
	public WebElement getTxtcancelled() {
		return txtcancelled;
	}
	
	


}
