package day6;

import org.checkerframework.common.util.count.report.qual.ReportOverride;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class aletrspopups {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		Alert myalert = driver.switchTo().alert();
		String s = myalert.getText();

		if (s.equals("I am a JS Alert")) {
			System.out.println("mached");
			myalert.accept();

		} else {
			System.out.println("not matched");
		}
		// driver.quit();

		// confirmation alert
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		Alert rr = driver.switchTo().alert();

		String s1 = rr.getText();
		if (s1.equals("I am a JS Confirm")) {
			System.out.println("mached");
			rr.accept();

		} else {
			System.out.println("not matched");
			rr.dismiss();
		}

		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();

		Alert prompt = driver.switchTo().alert();
		prompt.sendKeys("pnkj");

		prompt.accept();
		System.out.println(driver.findElement(By.xpath("//p[@id='result']")).getText());

		driver.quit();
	}
}
