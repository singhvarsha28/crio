package Pack1;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Exampl {

	public static void main(String[] args) {
		System.setProperty("webdriver.gecko.driver","C:\\Users\\Varsha\\Downloads\\geckodriver-v0.32.2-win64\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]")).sendKeys("Sofa set");
		
		driver.findElement(By.xpath("//input[@id=\"nav-search-submit-button\"]")).click();
		
		// TODO Auto-generated method stub

	}

}
