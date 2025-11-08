package Pack1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Swigy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver","C:\\Users\\Varsha\\Downloads\\geckodriver-v0.32.2-win64\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://www.swiggy.com/");
		
		driver.manage().window().maximize();
		
        driver.findElements(By.xpath("//*[@id=\"root\"]/div[1]/header/div/div/ul/li[5]/div/span[2]"));
       

	driver.findElement(By.xpath("//input[@class=\'_2FkHZ\']"));
		

	}

}
