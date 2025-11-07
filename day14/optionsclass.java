package day14;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import day12.newtablink;

public class optionsclass {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new");
		
		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com");
		String title = driver.getTitle();
		System.out.println(title);
		// Thread.sleep(5000);
		if (title.equals("Automation Testing Practice")) {
			System.out.println("Passed");
		} else {
			System.out.println("Filed");
		}
		Thread.sleep(1000);
		driver.close();
	}

}
