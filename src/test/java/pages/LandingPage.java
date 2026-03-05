package pages;

import org.openqa.selenium.By;

import base.Page;

public class LandingPage extends Page {
	
	
	public void updateStatus() {
		
	}
	public MyProfile gotoProfile() {
	driver.findElement(By.xpath("//*[@id=\"navItem_100050875267661\"]/a/div")).click();
	return new MyProfile();
	}
	
	
}
//*[@id="navItem_100050875267661"]/a/div
//*[@id="navItem_100050875267661"]/a/div