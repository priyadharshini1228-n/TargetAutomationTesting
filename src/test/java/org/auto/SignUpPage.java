package org.auto;

import java.util.Scanner;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class SignUpPage extends BaseClass{
	static String code;
	
	//constructor
		SignUpPage(){
			PageFactory.initElements( driver, this);
		}
	//----->Sign in Navigation
		@FindBy(xpath="//button[contains(text(),'Sign in')]")
		private WebElement signin;
		
		public WebElement getSignIn() {
			mouseClick(signin);
			return signin;		
		}
		
		//----->Sign up
		@FindBys({
			@FindBy(id ="username"),
			@FindBy(xpath = "//input[@inputmode='email']")
			})
		private WebElement signup;
		public WebElement getSignUp(){
			return signup;
		}
		
		//----->subSignup
		@FindAll({ @FindBy(id="login"),
			@FindBy(xpath = "//button[@type='submit']")})
		private WebElement login;
		
		public WebElement getLogin() {
			return login;
		}
		
		@FindBy(xpath="//span[text()='Get a code']")
		private WebElement getcode;
		
		public WebElement getCode() {
			return getcode;
		}
		
		@FindBy(xpath = "//input[@type='tel']")
		private WebElement fillcode;
		
		Scanner sc = new Scanner(System.in);
		public WebElement fillCode() {
			System.out.println("Enter Code:");
            code = sc.next();      
			return fillcode;
		}
		
		@FindBy(xpath = "//button[@type='submit']")
		private WebElement verifycode;
		
		public WebElement verifyCode() {
			return verifycode;
		}
		
		@FindBy(xpath = "//button[text()='Maybe later']")
		private WebElement skip;
		
		public WebElement skipContent() {
			return skip;
		}
		
		@FindBys({
			@FindBy(xpath = "//button[@type='button']"),
			@FindBy(xpath="//button[text()='Maybe later']")})
		private WebElement skipkey;
		
		public WebElement skipPassKey() {
			return skipkey;
		}
}
