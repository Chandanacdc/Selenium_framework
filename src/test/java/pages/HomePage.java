package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import base.Page;

public class HomePage extends Page{

	
	public LandingPage dologin(String username, String password ) {
		driver.findElement(By.id("email")).sendKeys(username);
		driver.findElement(By.id("pass")).sendKeys(password);
		new Actions(driver).sendKeys(Keys.ENTER).perform();
		return new LandingPage();
		
	}
		
	public void createAccount(String firstname, String surname, String password) {
		
		
		
	}
	public void validatelinks() {
		
	}
}
