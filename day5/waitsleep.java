package day5;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class waitsleep {

	public static void main(String[] args)  {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		// Thread.sleep(3000);
		boolean v = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();

		System.out.println("Display status " + v);

		boolean t = driver.findElement(By.xpath("//input[@placeholder='Username']")).isEnabled();
		System.out.println("it is enabled" + t);
		driver.close();

	}

}
