package day17testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import day12.newtablink;
/*
 * open application
 * test logo
 * login
 * close
 * */
public class firsttestcasetestng {
	WebDriver driver = new ChromeDriver();
 @Test(priority = 1)
	void open(){
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
 @Test(priority = 2)
	void testlogo() throws InterruptedException{
	 Thread.sleep(2000);
	boolean logo= driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
	System.out.println("Status is = "+logo);
 }
 @Test(priority = 3)
	void login() throws InterruptedException{
	 Thread.sleep(2000);
	 driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	 driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
	 driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
	}
 @Test(priority = 4)
	void close() throws InterruptedException{
	 Thread.sleep(2000);

		driver.close();
	}
}
