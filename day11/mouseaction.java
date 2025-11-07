package day11;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouseaction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com");
		WebElement hover = driver.findElement(By.xpath("//button[normalize-space()='Point Me']"));
		Actions act = new Actions(driver);
		act.moveToElement(hover).click().build().perform();
		Thread.sleep(5000);

		WebElement entertext = driver.findElement(By.xpath("//input[@id='field1']"));
		entertext.clear();
		entertext.sendKeys("Pnkj");
		System.out.println(entertext.getAttribute("value"));
		WebElement button = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		WebElement box2 = driver.findElement(By.xpath("//input[@id='field2']"));
		System.out.println(box2.getAttribute("value"));
		Actions act1 = new Actions(driver);
		act1.doubleClick(button).perform();
		if (box2.getAttribute("value").equals("Pnkj")) {
			System.out.println("text is copied");
		} else {
			System.out.println("text is not copied");
		}
	}

}
