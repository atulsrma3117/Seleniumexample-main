package day5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		Set<String> Windowid = driver.getWindowHandles();
	/*	List<String> wl = new ArrayList(Windowid);
		String parent = wl.get(0);
		String child = wl.get(1);
		driver.switchTo().window(child);
		System.out.println(driver.getTitle());
		driver.switchTo().window(parent);
		String ff =driver.getTitle();
		if (ff.equals("Human Resources Management Software")) {
			driver.close();
		}*/
		for(String winid:Windowid) {
			String title=driver.switchTo().window(winid).getTitle();
			System.out.println(title);
		}
		
	}

}
