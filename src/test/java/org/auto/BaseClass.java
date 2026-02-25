package org.auto;

import java.awt.AWTException;
import java.awt.Robot;
//import java.awt.AWTException;
//import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	
	static WebDriver driver;
	static Actions a;
	static Robot r;
	
   public static void webLauncher(String browser){
	   if(browser.equalsIgnoreCase("Chrome")) {
	   WebDriverManager.chromedriver().setup();
	   driver = new ChromeDriver();
	   }
	   else if (browser.equalsIgnoreCase("Edge")) {
		   WebDriverManager.edgedriver().setup();
		   driver = new EdgeDriver();
	   }
	   else {
		   System.err.println("Invalid Browser");
	   }
}
   public static void urlLauncher(String url) {
	   driver.get(url);
}
   public static void close() {
	driver.quit();
}
   public static void maximise() {
	driver.manage().window().maximize();
} 

   //actions cs mouse click
   public static void mouseClick(WebElement c) {
	a = new Actions(driver);
	a.click(c).perform();
}
   //right click
   public static void rightClick(WebElement rc) {
	a.contextClick(rc).perform();
}
//   //robot class
   public static void copy() throws AWTException{
	   r =new Robot();
	   r.keyPress(KeyEvent.VK_CONTROL);
	   r.keyPress(KeyEvent.VK_V);
	   r.keyRelease(KeyEvent.VK_V);
	   r.keyRelease(KeyEvent.VK_CONTROL);
}
   public static File screenshot(String name)throws IOException {
       TakesScreenshot t =(TakesScreenshot)driver;
       File src = t.getScreenshotAs(OutputType.FILE);
       File destin = new File("D:\\FirstProject\\src\\test\\java\\Screenshots"+name+".png");
       FileUtils.copyFile(src, destin);
       return destin;
}
   public static void newTab() throws AWTException{
	   r = new Robot();
	   r.keyPress(KeyEvent.VK_CONTROL);
	   r.keyPress(KeyEvent.VK_T);
	   r.keyRelease(KeyEvent.VK_T);
	   r.keyRelease(KeyEvent.VK_CONTROL);

}
   public static void windowsSwitch(int i) {
	   Set<String> allwindows = driver.getWindowHandles();
	   List<String> l = new LinkedList<>();
	   l.addAll(allwindows);
	   driver.switchTo().window(l.get(i));

}
  public static void waits(int sec) throws InterruptedException {
	  Thread.sleep(sec);
  }
}
 