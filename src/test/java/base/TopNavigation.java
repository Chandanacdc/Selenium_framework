package base;

import org.openqa.selenium.By;

import pages.LandingPage;

public class TopNavigation {
//	WebDriver driver;
//	public TopNavigation(WebDriver driver) {
//		this.driver=driver;
//	}
	public void logOut() {
		Page.driver.findElement(By.id("userNavigationLabel")).click();
		Page.driver.findElement(By.xpath("//span[contains(text(),'Log Out')]")).click();
	}
	public LandingPage gotoHome() {
		Page.driver.findElement(By.xpath("//*[@id=\"js_2\"]/div/div/div[1]/div[1]/h1/a/span")).click();
		return new LandingPage();
	}
}
