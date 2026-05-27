package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginPage {
	
	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"velaHeader\"]/section/div[2]/div/div/div[4]/div[3]/ul/li[1]/a")
	WebElement loginButton;
	
	@FindBy(id = "CustomerEmail")
	WebElement email;

	@FindBy(id = "CustomerPassword")
	WebElement password;
	
	@FindBy(xpath = "//*[@id=\"customer_login\"]/div/div[3]/input")
	WebElement submitButton;
	
	@FindBy(xpath = "//*[@id=\"velaMegamenu\"]/nav/ul/li[1]/a[1]/span")
	WebElement collect;
	
	@FindBy(xpath = "")
	WebElement collect1;
	
	@FindBy(className = "boost-sd__sorting-button")
	WebElement sort;
	
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void login() {
		
		loginButton.click();
		email.sendKeys("Demouserbot07@gmail.com");		
		password.sendKeys("123123");
		submitButton.click();
	}
	
	public void urlValidate() {
		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://www.houseofem5.com/account";

		Assert.assertEquals(actualUrl, expectedUrl);
	}
	
	public void collection() {
		collect.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"megaDropdown21\"]/div/div/div/div/div/div[1]/div/div/div/a")));
		element.click();
		
	}
	
	public void sorting() {
		new Actions(driver).scrollToElement(sort).perform();
		sort.click();
		Select dropdown = new Select(sort);
		dropdown.selectByVisibleText("Price descending");
	}

}
