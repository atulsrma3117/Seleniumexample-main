package day12;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class keyboardaction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://text-compare.com/");
		driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("pnkj");
		Actions act = new Actions(driver);
		// Ctrl+A

		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		// Ctrl+C
		act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();

		// Tab
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();

		// Ctrl+V
		act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
Thread.sleep(2000);
		//open link in new tab
		
		WebElement open = 	driver.findElement(By.xpath("driver.findElement(By.xpath(\"//a[@id='logo']\"))"));
		Actions act1 = new Actions(driver);
		act1.keyDown(Keys.CONTROL).click(open).keyDown(Keys.CONTROL).perform();

		
		
	}

}
