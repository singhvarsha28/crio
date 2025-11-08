package Pack1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public interface LinkdIn {
	
	public static void main (String[]args) {
		
		System.setProperty("webdriver.gecko.driver","C:\\Users\\Varsha\\Downloads\\geckodriver-v0.32.2-win64\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		//launch the url
		driver.navigate().to("https://www.linkedin.com/home");
		//driver.findElement(By.className("nav__button-secondary btn-md btn-secondary-emphasis")).click();
		
		//user Email,passward and click sign button 
		
		driver.findElement(By.xpath("//input[@id=\'session_key\']")).sendKeys("varshasingh072@gmail.com");
		
		driver.findElement(By.xpath("//input[@id=\'session_password\']")).sendKeys("varsha028");
		
		driver.findElement(By.xpath("//*[@id=\"main-content\"]/section[1]/div/div/form[1]/div[2]/button")).click();
	
		
		
		
		
		
		
		
		
	}

}
