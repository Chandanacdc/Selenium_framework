package testcases;

import org.testng.annotations.Test;

import pages.HomePage;
import pages.LandingPage;

public class LoginTest {

	@Test
	public void dologin() {
		HomePage home=new HomePage();
		home.dologin("chandnyroy@gmail.com", "chandy@95");
	}
}
