package org.auto;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TargetWebTesting extends BaseClass{
	public static void main(String[] args) throws IOException, InterruptedException {
		webLauncher("chrome");
		urlLauncher("https://www.target.com");
	    maximise();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
		HomePage h = new HomePage();
		SignUpPage s = new SignUpPage();
     	h.getAccount();
		s.getSignIn();
		s.getSignUp().sendKeys("madhun5828@gmail.com");
		s.getLogin().click();
		s.getCode().click();
	    screenshot("Login");
		s.fillCode().sendKeys(SignUpPage.code);
		s.verifyCode().click();
		s.skipContent().click();
		s.skipPassKey().click();
		
		waits(5000);
		//driver.navigate().to("https://www.target.com");
		h.getSearch().sendKeys("Feastables");
		WebElement search = driver.findElement(By.xpath("//button[@aria-label='search']"));
		mouseClick(search);
     	close();
	}

}
