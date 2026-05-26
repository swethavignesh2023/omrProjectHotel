 package com.omrbranch.pages;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.utility.BaseClass;

public class LoginPage extends BaseClass {
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="email")
	private WebElement txtUserName;
	@FindBy(id="pass")
	private WebElement txtPassword;
	@FindBy(xpath = "//button[text()='Login']")
	private WebElement btnLogin;
	
	@FindBy(xpath = "//b[contains(text(),'Invalid ')]")
	private WebElement invalidpswd;
	
	public WebElement getTxtUserName() {
		return txtUserName;
	}
	public WebElement getTxtPassword() {
		return txtPassword;
	}
	public WebElement getBtnLogin() {
		return btnLogin;
	}
	public WebElement getInvalidpswd() {
		return invalidpswd;
	}
	
	public void login(String username, String password) {
		sendKeysElement(txtUserName, username);
		sendKeysElement(txtPassword, password);
		clickElement(btnLogin);	
	}
	
	public void loginwithEnter(String username, String password) {
		sendKeysElement(txtUserName, username);
		sendKeysElementEnter(txtPassword, password);
		//clickElement(btnLogin);	
	} 
	public String getInvalidMessageText() {
		String txtInvalid = getTextElement(invalidpswd);
		String txtInvalidMessage = txtInvalid.substring(0,58);
		System.out.println(txtInvalidMessage);
		return txtInvalidMessage;
	
	}
   
}
