import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Selenium {
	WebDriver driver;
	WebDriverWait wait;

	public void login() throws InterruptedException {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/");
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement username = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		username.sendKeys("Admin");

		WebElement password = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']")));
		password.sendKeys("admin123");

		WebElement loginbtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=' Login ']")));
		loginbtn.click();

	}

	public void dashboard() {
		String title = driver.getTitle();
		System.out.println(title);

		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);

		WebElement dashboard = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));
		boolean isdisplayed = dashboard.isDisplayed();
		System.out.println(isdisplayed);
		Assert.assertTrue(isdisplayed);
	}
	
	public void admin()
	{
		WebElement admin=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Admin']")));
		admin.click();
		

		
	}

	public static void main(String[] args) throws InterruptedException {
		Selenium obj = new Selenium();
		obj.login();
		obj.dashboard();
		obj.admin();
	}
}