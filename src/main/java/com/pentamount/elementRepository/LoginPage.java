package com.pentamount.elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.pentamount.genericUtility.WebDriverUtility;

public class LoginPage {

	//Constructor
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//Elements
	@FindBy(id="txtUsername")
	private WebElement userNameInputField;
	@FindBy(id="txtPassword")
	private WebElement asswordInputField;
	@FindBy(id = "btnLogin")
	private WebElement logInButtonElement;
	
	
	//Business library/Methods
	public void loginAction(String userName, String password) {
		WebDriverUtility.getInstance().waitUntilElementVisible(logInButtonElement);
		userNameInputField.sendKeys(userName);
		asswordInputField.sendKeys(password);
		logInButtonElement.click();
	}
	}
