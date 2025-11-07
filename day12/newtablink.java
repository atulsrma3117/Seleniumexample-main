package day12;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class newtablink {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://jqueryui.com/datepicker/");
		WebElement open = driver.findElement(By.xpath("//a[normalize-space()='Draggable']"));

		// open link in new tab

		Actions act = new Actions(driver);
		act.keyDown(Keys.CONTROL).click(open).keyDown(Keys.CONTROL).perform();
		List<String> win = new ArrayList(driver.getWindowHandles());
		driver.switchTo().window(win.get(1));
		driver.findElement(By.xpath("/html[1]/body[1]/div[1]/nav[1]/div[1]/ul[1]/li[8]/a[1]")).click();
		Thread.sleep(1000);
		driver.switchTo().window(win.get(0));
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("sss");

		
		driver.switchTo().newWindow(WindowType.WINDOW);
		
		driver.get("https://pnkj.com");

	}

}
