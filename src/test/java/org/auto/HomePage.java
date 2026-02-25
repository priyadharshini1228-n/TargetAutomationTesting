package org.auto;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BaseClass{
	//constructor
	HomePage(){
		PageFactory.initElements( driver, this);
	}
	//---->Searching
	@FindBys({
		@FindBy(name ="searchTerm"),
		@FindBy(id = "search")
	})
	private WebElement search;

	public WebElement getSearch() {
		return search;
	}
	//-----> Account
	@FindBy(xpath="//span[text()='Account']")
	private WebElement account;
	
	public WebElement getAccount() {
		mouseClick(account);
		return account;	
	}
	
}
