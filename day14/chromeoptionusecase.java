package day14;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import day12.newtablink;

public class chromeoptionusecase {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		//options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		options.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.opencart.com");
		String title=driver.getTitle();
		System.out.println(title);
		Thread.sleep(5000);
		if(title.equals("Your Store")) {
			System.out.println("Passed");
		}else {
			System.out.println("Filed");
		}
		driver.close();
	
	}

}
