package day7;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import net.bytebuddy.asm.Advice.Argument;

public class iframehandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://ui.vision/demo/webtest/frames/");

		WebElement fram = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(fram);
		driver.findElement(By.xpath("(//input[@name='mytext1'])[1]")).sendKeys("sd");
		driver.switchTo().defaultContent();
		WebElement fram1 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(fram1);

		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("you");
		driver.switchTo().defaultContent();
		WebElement fram2 = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(fram2);

		driver.findElement(By.xpath("(//input[@name='mytext3'])[1]")).sendKeys("is");
		// using index
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		WebElement ed = driver.findElement(By.xpath("(//div[@id='i6']//div[@class='AB7Lab Id5V1']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("argument[0].click();", ed);

	}

}
