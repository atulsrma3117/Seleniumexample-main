package day14;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import day12.newtablink;

public class screenshot {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com");
		TakesScreenshot t = (TakesScreenshot) driver;
		File sf = t.getScreenshotAs(OutputType.FILE);
		File tf = new File("C:\\Users\\klaus\\Desktop\\Study\\new.png");
		sf.renameTo(tf);

		WebElement sa = driver.findElement(By.xpath("//div[@id='broken-links']"));
		File sff = sa.getScreenshotAs(OutputType.FILE);
		File tff = new File("C:\\Users\\klaus\\Desktop\\Study\\new1.png");
		sff.renameTo(tff);
		driver.close();
	}

}
