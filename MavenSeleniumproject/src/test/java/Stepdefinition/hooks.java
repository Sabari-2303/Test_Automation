package Stepdefinition;


import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import PageObject.homepage;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks {
	
	public static WebDriver driver;
	public static WebDriverWait wait;

  @Before
  public void beforeTest() {
	  Map<String, Object> prefs = new HashMap<String, Object>();
	  prefs.put("profile.managed_default_content_settings.images", 2);
	  EdgeOptions edgeoptions=new EdgeOptions();
	  edgeoptions.setExperimentalOption("prefs", prefs);
	  
	  	driver=new EdgeDriver(edgeoptions);
		driver.get("https://sampleapp.tricentis.com/101/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		wait=new  WebDriverWait(driver,Duration.ofSeconds(50));
		
  }
  @Before("@vehicledata")
  public void beforeVehicledataTest() {
	  homepage hp=new homepage(hooks.driver);
		hp.clickMotorcycle();
  }
  @Before("@insurancedata")
  public void beforeInsurancedataTest() {
	  homepage hp=new homepage(hooks.driver);
		hp.clickMotorcycle();
		driver.findElement(By.xpath("//*[@id=\"enterinsurantdata\"]")).click();
  }
  @Before("@productdata")
  public void beforeProductdataTest() {
	  homepage hp=new homepage(hooks.driver);
		hp.clickMotorcycle();
		driver.findElement(By.xpath("//*[@id=\"enterproductdata\"]")).click();
  }
  @Before("@priceoption")
  public void beforePriceoptionTest() {
	  homepage hp=new homepage(hooks.driver);
		hp.clickMotorcycle();
  }
  @Before("@sendquote")
  public void beforeSendquoteTest() {
	  homepage hp=new homepage(hooks.driver);
		hp.clickMotorcycle();
  }

  @After
  public void afterTest() {
	  driver.quit();
	  
  }

}
