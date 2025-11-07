package day13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javaexe {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com");
		// driver.get("https://demo.nopcommerce.com/");

		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("pnkj");
		WebElement exe = driver.findElement(By.xpath("//input[@id='email']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value','pnkjsrma')", exe);
		WebElement click = driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click()", click);
		// Scrolldown
		js.executeScript("window.scrollBy(0,300)", "");
		System.out.println(js.executeScript("return window.pageYOffset", ""));

		WebElement Scroll = driver.findElement(By.xpath("//h2[normalize-space()='Footer Links']"));
		js.executeScript("arguments[0].scrollIntoView();", Scroll);
		System.out.println(js.executeScript("return window.pageYOffset;"));
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset"));
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset"));

	}

}
