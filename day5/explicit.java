package day5;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class explicit {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		WebElement gh=wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//input[@placeholder='Username']"))));
gh.sendKeys("admin");
		

		boolean t = driver.findElement(By.xpath("//input[@placeholder='Username']")).isEnabled();
		System.out.println("it is enabled" + t);
		driver.close();


	}

}
