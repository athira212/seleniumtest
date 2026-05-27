package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class TitlePage {
	WebDriver driver;


	public TitlePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void titleVerify() {
		
		String actualTitle = driver.getTitle();
		String expectedTitle = "Best Body Perfume Brand for Men and Women Online in India – House of EM5";
		Assert.assertEquals(actualTitle, expectedTitle);
        
	}

}
