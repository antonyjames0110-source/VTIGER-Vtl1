package vtiger;

import org.testng.annotations.Test;

import baseclassutility.Base_class;
import practice.objectRepository.LoginPage;

public class LoginTest extends Base_class{

	 
		@Test
		public void LoginTest() {
		LoginPage lp=new LoginPage(driver);
		//lp.loginToapp(url,username,password);

	}

}
