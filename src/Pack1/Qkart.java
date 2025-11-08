package Pack1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Qkart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//luanch Firefox 
		System.setProperty("webdriver.gecko.driver","C:\\Users\\Varsha\\Downloads\\geckodriver-v0.32.2-win64\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		// open to url
		driver.get("https://www.google.co.in");
		
		//Find the locator using xpath
		//WebElement var = driver.findElement(By.xpath("//input[@class='gLFyf']"));
		WebElement var = driver.findElement(By.className("gLFyf"));
		//search amazon
		var.sendKeys("amazon");
	
		var.sendKeys(Keys.ENTER);
	
		Boolean v =driver.findElement(By.xpath("(//span[text()='https://www.amazon.in'])[1] | (//cite[text()='https://www.amazon.com'] )[1]")).isDisplayed();
		System.out.println(v);
		driver.close();
	}

}
