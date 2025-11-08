package Pack1;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Time {

	public static void main(String[] args) {
		
		//LUANCH FIREFOX	
		
		System.setProperty("webdriver.gecko.driver","C:\\Users\\Varsha\\Downloads\\geckodriver-v0.32.2-win64\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		// open the url
		
		driver.get("https://ernx-consumer.vercel.app/login");
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("varshasingh072@gmail.com");
		
		driver.findElement(By.xpath("/html/body/div/div[1]/div/div[2]/form/button")).click();
		
		driver.manage().window().maximize();
		//move to next page 
		//Enter the code 
		//Box 0
		
		driver.findElement(By.xpath("//input[@id='otp-0']")).sendKeys("5");
		driver.findElement(By.xpath("//input[@id='otp-1']")).sendKeys("0");
		driver.findElement(By.xpath("//input[@id='otp-2']")).sendKeys("9");
		driver.findElement(By.xpath("//input[@id='otp-3']")).sendKeys("4");
		
		// Next page create account 
		driver.findElement(By.xpath("[//input@name='first_name']")).sendKeys("Varsha");
		driver.findElement(By.xpath("//input[@name='last_name']")).sendKeys("Singh");
		// Click to button 
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		// create add yourself 
		driver.findElement(By.xpath("//button[@class='bdark shadow-2xl place-items-center justify-center z-10  gap-1 flex space-x-6  pfont-700 text-white p-5 text-sm rounded-full w-[90%] ']")).click();
		
		// add a child/ ypurself 
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("titu");
		// gender 
		driver.findElement(By.className("class=\"text-center capitalize text-[#9C9B9B]\"")).click();
		
		driver.findElement(By.xpath("//button[@class='bdark shadow-2xl place-items-center justify-center z-10  gap-1 flex space-x-6  pfont-700 text-white p-5 text-sm rounded-full w-[90%] ']")).click();
		// choose character
		driver.findElement(By.className("class=\"h-[60px] w-[60px]\"")).click();
		driver.findElement(By.xpath("//button[@class='bdark shadow-2xl place-items-center justify-center z-10  gap-1 flex space-x-6  pfont-700 text-white p-5 text-sm rounded-full w-[90%] ']")).click();
	    // click to search button or optional 
		driver.findElement(By.xpath("//input[@type='search']"));
		
		// click ENRX dev test 
		driver.findElement(By.className("class=\"flex justify-between items-center\"")).click();
		driver.findElement(By.xpath("//button[@class='bdark shadow-2xl place-items-center justify-center z-10  gap-1 flex space-x-6  pfont-700 text-white p-5 text-sm rounded-full w-[90%] ']")).click();
	       
        // choose a palette 
		driver.findElement(By.className("class=\"lucide lucide-check absolute z-20 size-8 top-2 left-2 text-white\"")).click();
		driver.findElement(By.xpath("//button[@class='bdark shadow-2xl place-items-center justify-center z-10  gap-1 flex space-x-6  pfont-700 text-white p-5 text-sm rounded-full w-[90%] ']")).click();
		
		driver.close();
	}

}
