package sampleHealeniumTestPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.epam.healenium.SelfHealingDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class samplehealeniumtest {
	
	public static void main(String[] args) {

		try {


			WebDriverManager.chromedriver().setup();

			ChromeOptions options = new ChromeOptions();

			WebDriver delegate = new ChromeDriver(options);

			SelfHealingDriver driver = SelfHealingDriver.create(delegate);


			// Navigate to a real page
			driver.get("https://www.wikipedia.org/");

			driver.findElement(By.xpath("//input[@id='searchInput']")).sendKeys("Am Aaron");

			Thread.sleep(3000);

			//driver.findElement(By.xpath("//*[@id='search-form']/fieldset/button/i")).click();



			driver.quit();

		} catch (Exception e) {
			e.getMessage();

		}

	}

}
