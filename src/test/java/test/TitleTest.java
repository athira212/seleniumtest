package test;

import org.testng.annotations.Test;

import base.EMBase;

public class TitleTest extends EMBase {

	@Test(priority = 1)
	public void homeMethod() throws Exception {
		title.titleVerify();
		//home.textPresent();

	}
}
