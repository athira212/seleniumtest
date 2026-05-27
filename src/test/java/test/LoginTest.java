package test;

import org.testng.annotations.Test;

import base.EMBase;

public class LoginTest extends EMBase {

	@Test(priority = 2)
	public void homeMethod() throws Exception {
		login.login();
		//login.urlValidate();
		login.collection();

		login.sorting();
	}
}
