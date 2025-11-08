package Pack1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class EduFund {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver","C:\\Users\\Varsha\\Downloads\\geckodriver-v0.32.2-win64\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://edufund.in/");
		
		driver.findElement(By.className("btn btn-primary")).click();
	
		driver.findElement(By.xpath("//input[@class=\'MuiInputBase-input MuiInput-input css-mnn31\']")).sendKeys("7000296767");
		
	 	driver.findElement(By.xpath("/html/body/div[3]/div[3]/div/div[2]/div/div[4]/button")).click();		
		
	}

}
