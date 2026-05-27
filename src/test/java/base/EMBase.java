package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page.LoginPage;
import page.TitlePage;

public class EMBase {

	public static WebDriver driver;
	
	public TitlePage title;
	public LoginPage login;
	//public KPAddProperty addProp;
	
		@BeforeTest
		public void setup() {

			driver = new ChromeDriver();
			driver.get("https://www.houseofem5.com/");
			driver.manage().window().maximize();
		}
		
		@BeforeMethod
		public void mthd() {
			title = new TitlePage(driver);
			login = new LoginPage(driver);
		}
		
		@AfterTest
		public void terdown()
		{
			driver.quit();
		}

	}

