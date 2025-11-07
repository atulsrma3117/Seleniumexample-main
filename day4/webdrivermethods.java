package day4;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class webdrivermethods {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());

		System.out.println(driver.getPageSource());
		Thread.sleep(3000);
		driver.findElement(
				By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		//System.out.println(driver.getWindowHandle());
		System.out.println(driver.getWindowHandles());
		
	}
}