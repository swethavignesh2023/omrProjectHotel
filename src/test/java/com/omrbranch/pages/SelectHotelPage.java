package com.omrbranch.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.utility.BaseClass;

public class SelectHotelPage extends BaseClass{
	public SelectHotelPage() {//a[text()='Suite']
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath= "//h5[text()='Select Hotel']")
	private WebElement txtSelectHotel;	
	@FindBy(xpath="//label[text()='Price low to high']")
	private WebElement clkLowtoHigh;
	 @FindBy(tagName="strong")
     private List<WebElement> lstPrices;
	
	@FindBy(xpath="//div[@class='col-md-5 hotel-suites']")
	private WebElement ListHotels;
	@FindBy(xpath="//div[@class='prize']")
	private WebElement prize;
	@FindBy(xpath="(//a[text()='Continue'])[3]")
	private WebElement btncontinue;
	@FindBy(xpath="//label[text()='Price High to low']")
	private WebElement clkHighToLow;
	@FindBy(xpath="//a[text()='Suite']")
	private WebElement txtRoomType;
	
	
	public WebElement getTxtRoomType() {
		return txtRoomType;
	}
	public WebElement getClkHighToLow() {
		return clkHighToLow;
	}
	public WebElement getListHotels() {
		return ListHotels;
	}
	public WebElement getPrize() {
		return prize;
	}
	public WebElement getBtncontinue() {
		return btncontinue;
	}
	public WebElement getTxtSelectHotel() {
		return txtSelectHotel;
	}
	public WebElement getClkLowtoHigh() {
		return clkLowtoHigh;
	}
	public String hotelSuccess() {		
		return getTextElement(txtSelectHotel);
	}
	public void lowToHigh() {		
		clickElement(clkLowtoHigh);;
	}
	public void highToLow() {
		clickElement(clkHighToLow);
	}
	public String getRoomtypefromHeader() {
		return getTextElement(txtRoomType);
	}
	public List<WebElement> getLstPrices() {
		return lstPrices;
	}

	public List<Integer> getAllPrices(){
   	 List<Integer> prices = new ArrayList<>();
   	 for (WebElement price : lstPrices) {
			String rate = getTextElement(price).replace("$","").replace(",","").trim();
			prices.add(Integer.parseInt(rate));
		}
   	 return prices;
    }


}
