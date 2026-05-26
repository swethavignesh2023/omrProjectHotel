package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BookHotelPage {
	@FindBy(xpath="//h2[contains(text(),'Book Hotel ')]")
	private WebElement txtbookhotel;
	@FindBy(xpath="(//input[@type='radio'])[1]")
	private WebElement rdotitle;
	@FindBy(name = "first_name")
	private WebElement txtFirstName;
	@FindBy(name = "last_name")
	private WebElement txtLastName;
	@FindBy(name = "phone")
	private WebElement txtPhone;
	@FindBy(name = "email")
	private WebElement txtemail;
	@FindBy(id="gst")
	private WebElement txtGst;
	@FindBy(name = "registration")
	private WebElement txtRegistration;
	@FindBy(id="company_name")
	private WebElement txtCompanyName;
	@FindBy(id="company_address")
	private WebElement txtCompanyAddress;
	@FindBy(xpath="(//button[text()='Next'])[1]")
	private WebElement btnNext;
	
	@FindBy(id="early")
	private WebElement txtEarly;
	@FindBy(id="other_request")
	private WebElement txtRequest;
	@FindBy(xpath="(//button[text()='Next'])[2]")
	private WebElement btnNext2;
	@FindBy(xpath="//div[@class='credit-card pm']")
	private WebElement btncredit;
	
	@FindBy(id="payment_type")
	private WebElement ddnCardType;
	@FindBy(id="card_type")
	private WebElement ddnSelectCard;
	@FindBy(id="card_no")
	private WebElement txtCardNo;
	@FindBy(id="card_name")
	private WebElement txtNameOnCard;
	@FindBy(id="card_month")
	private WebElement ddnSelectMonth;
	@FindBy(id="cvv")
	private WebElement txtCvv;
	@FindBy(id="submitBtn")
	private WebElement btnSubmet;
	
	public WebElement getTxtbookhotel() {
		return txtbookhotel;
	}
	public WebElement getRdotitle() {
		return rdotitle;
	}
	public WebElement getTxtFirstName() {
		return txtFirstName;
	}
	public WebElement getTxtLastName() {
		return txtLastName;
	}
	public WebElement getTxtPhone() {
		return txtPhone;
	}
	public WebElement getTxtemail() {
		return txtemail;
	}
	public WebElement getTxtGst() {
		return txtGst;
	}
	public WebElement getTxtRegistration() {
		return txtRegistration;
	}
	public WebElement getTxtCompanyName() {
		return txtCompanyName;
	}
	public WebElement getTxtCompanyAddress() {
		return txtCompanyAddress;
	}
	public WebElement getBtnNext() {
		return btnNext;
	}
	public WebElement getTxtEarly() {
		return txtEarly;
	}
	public WebElement getTxtRequest() {
		return txtRequest;
	}
	public WebElement getBtnNext2() {
		return btnNext2;
	}
	public WebElement getBtncredit() {
		return btncredit;
	}
	public WebElement getDdnCardType() {
		return ddnCardType;
	}
	public WebElement getDdnSelectCard() {
		return ddnSelectCard;
	}
	public WebElement getTxtCardNo() {
		return txtCardNo;
	}
	public WebElement getTxtNameOnCard() {
		return txtNameOnCard;
	}
	public WebElement getDdnSelectMonth() {
		return ddnSelectMonth;
	}
	public WebElement getTxtCvv() {
		return txtCvv;
	}
	public WebElement getBtnSubmet() {
		return btnSubmet;
	}
	
	

}
