package workingwith_locator;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;


public class locator {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptop");
		Thread.sleep(2000);
		driver.findElement(By.id("nav-search-submit-button")).click();
		Thread.sleep(4000);
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.name("email")).sendKeys("nikhilrawalbca015@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.name("pass")).sendKeys("Nikhil123#");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@value=\"1\"]")).click();
		
	    driver.get("https://www.facebook.com/");
	    Thread.sleep(3000);
		driver.findElement(By.linkText("Forgotten password?")).click();
		Thread.sleep(4000);
		driver.get("https://www.youtube.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		//driver.findElement(By.partialLinkText("Abou")).click();
		String url = driver.getCurrentUrl();
		System.out.println(url);
		String title = driver.getTitle();
		 System.out.println(title);
		 driver.quit();

	}

}
