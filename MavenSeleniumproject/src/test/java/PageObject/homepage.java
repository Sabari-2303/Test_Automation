package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Stepdefinition.hooks;

public class homepage {
WebDriver driver;
	
	public homepage(WebDriver driver) {
		this.driver=driver;
	}
	
	public static void clickMotorcycle() {
		hooks.driver.findElement(By.id("nav_motorcycle")).click();
	}
	public static void clickPONext() {
		hooks.driver.findElement(By.id("nextsendquote")).click();
	}
	
	
	

}

