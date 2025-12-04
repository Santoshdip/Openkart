package testCases;

import static org.testng.Assert.assertTrue;

import org.apache.poi.ss.formula.functions.PPMT;
import org.testng.Assert;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC002_LoginTest extends BaseClass {
	
	
	public void verify_Login() {
		
		try {
			
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
			
			LoginPage lp=new LoginPage(driver);
			lp.setEmail(p.getProperty("email"));
			lp.setPassword(p.getProperty("password"));
			lp.clickLogin();
			
			MyAccountPage macc=new MyAccountPage(driver);
			boolean targetPage=macc.isMyAccountPageExists();
			Assert.assertTrue(targetPage);
			
			
		}catch(Exception e) {
			Assert.fail();
		}
	}

}
