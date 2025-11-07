package day2;

import java.awt.geom.Area;
import java.sql.Driver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.w3c.dom.stylesheets.LinkStyle;

import net.bytebuddy.agent.builder.AgentBuilder.RedefinitionStrategy.BatchAllocator.ForTotal;

public class locators {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.opencart.com");
		driver.findElement(By.name("search")).sendKeys("Java");
		Boolean logodispay = driver.findElement(By.id("logo")).isDisplayed();
		System.out.println(logodispay);
		driver.findElement(By.linkText("Tablets")).click();
		Thread.sleep(5000);
		//driver.findElement(By.partialLinkText("blets")).click();
		
		// Class name

		List<WebElement> headerlink = driver.findElements(By.className("list-inline-item"));
		System.out.println("Total links are " + headerlink.size());
		List<WebElement> headerlink1 = driver.findElements(By.tagName("a"));
		System.out.println("Total tag links are " + headerlink1.size());
		List<WebElement> headerlink2 = driver.findElements(By.tagName("img"));
		System.out.println("Total images are " + headerlink2.size());

		Thread.sleep(500);
		driver.close();
	}

}
