package day9;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosuggestion {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");
		Thread.sleep(2000);
		List<WebElement> ar = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));

		/*
		 * System.out.println(ar.size()); for(int i =0;i<ar.size();i++) {
		 * ar.get(i).getText(); if(ar.get(i).getText().equals("selenium")) {
		 * ar.get(i).click(); break; }
		 */

		for (WebElement de : ar) {
			System.out.println(de.getText());
			if (de.getText().equals("selenium")) {
				de.click();
				break;

			}
		}
	}
}