package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class condtional {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
		boolean v = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();

		System.out.println("Display status " + v);
		
		boolean t=  driver.findElement(By.xpath("//input[@placeholder='Username']")).isEnabled();
		System.out.println("it is enabled"+t);
		driver.close();
		
	}

}
