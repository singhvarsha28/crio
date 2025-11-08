package Pack1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Redbus {

	public static void main(String[] args) throws InterruptedException{
        System.setProperty("webdriver.gecko.driver","C:\\Users\\Varsha\\Downloads\\geckodriver-v0.32.2-win64\\geckodriver.exe");
        WebDriver driver = new FirefoxDriver();
        //launch app
        driver.get("https://www.redbus.in/");
        
        driver.findElement(By.xpath("//input[@id='src']")).sendKeys("Koyambedu, Chennai");
        //driver.findElement(By.xpath("//li[@data-id='123']")).click();
        Thread.sleep(1000);
        driver.findElement(By.className("selected")).click();
        
        driver.findElement(By.xpath("//input[@id='dest']")).sendKeys("ISBT Kashmiri Gate, Delhi");
        Thread.sleep(1000);
        
        driver.findElement(By.className("selected")).click();
        
        Thread.sleep(2000);
        // click on current date Using Locator "Xpath" Name class='current day'
        driver.findElement(By.xpath("//td[@class='current day']")).click();
        // Click on Search Button Using Locator "ID" id='search_btn'
        driver.findElement(By.id("search_btn")).click();
        
        
        // Wait for 30 seconds  
        Thread.sleep(2000);
        // Count the number of buses Using Locator "Class" Name class='f-bold busFound'
        String numofBuses=driver.findElement(By.xpath("(//span[@class='f-bold'])[3]")).getText();
        System.out.print("There are "+ numofBuses+" of buses");
        // Click on Fare Using Locator "XPath" //a[text()='Fare']
        driver.findElement(By.xpath("//a[text()='Fare']")).click();
        // Find the cheapest  Using Locator "XPath" (//div[@class='fare d-block'])[1]
        String fare=driver.findElement(By.xpath("(//div[@class='fare d-block'])[1]")).getText();
        System.out.println(" and the cheapest fare among the buses is "+ fare);
        System.out.println("end Test case: testCase02");
        
	}

	
}
