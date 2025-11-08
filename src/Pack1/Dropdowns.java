package Pack1;

//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.support.ui.Select;
//
//public class Dropdowns {
//
//	public static void main(String[] args) throws InterruptedException {
//		// TODO Auto-generated method stub
//		System.setProperty("webdriver.gecko.driver","C:\\Users\\Varsha\\Downloads\\geckodriver-v0.32.2-win64\\geckodriver.exe");
//		WebDriver driver = new FirefoxDriver();
//		
//		//launch the url
//		driver.navigate().to("https://formstone.it/components/dropdown/demo/");
//		//Thread.sleep(3000);
//		//Select var = new Select(driver.findElement(By.xpath("//button[@id='demo_basic-dropdown-selected']")));
//		WebElement ele = driver.findElement(By.xpath("//select[@id='demo_basic']"));
//		Select var = new Select(ele);
//		Thread.sleep(1000);
//		var.selectByValue("2");
//		
//		
//		
//	}
//}
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Dropdowns {

    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.gecko.driver","C:\\Users\\Varsha\\Downloads\\geckodriver-v0.32.2-win64\\geckodriver.exe");
        WebDriver driver = new FirefoxDriver();

        // launch the url
        driver.navigate().to("https://formstone.it/components/dropdown/demo/");

        // Wait for the dropdown element to become visible
        WebElement ele = driver.findElement(By.xpath("//select[@id='demo_basic']"));

        // Select an option from the dropdown
        Select dropdown = new Select(ele);
        dropdown.selectByValue("2");

        // Close the browser
        //driver.quit();
    }
}







