package testcases;

import org.testng.annotations.Test;

import base.Page;
import pages.LandingPage;
import pages.MyProfile;

public class UploadPhoto {

	@Test
	public void uploadPhoto() {
		//LandingPage lp=LandingPage.topnav.gotoHome();
		LandingPage lp=new LandingPage();
		MyProfile mp=lp.gotoProfile();
		mp.uploadPhoto();
		Page.topnav.logOut();

		
	}
}
