package rough;

import base.Page;
import pages.HomePage;
import pages.LandingPage;
import pages.MyProfile;


public class Login {
	
public static void main(String args[]) {
	
	HomePage home=new HomePage();
	LandingPage lp=home.dologin("chandnyroy@gmail.com", "chandy@95");
	MyProfile mp=lp.gotoProfile();
	mp.uploadPhoto();
	Page.topnav.logOut();
	
	//new HomePage().dologin("chandnyroy@gmail.com", "chandy@95").gotoProfile().uploadPhoto();
	
}
}
