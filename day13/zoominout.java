package day13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class zoominout {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().minimize();
	Thread.sleep(1000);
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(1000);
	js.executeScript("document.body.style.zoom='50%'");
	Thread.sleep(1000);
	js.executeScript("document.body.style.zoom='100%'");
		
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\klaus\\Desktop\\Study\\selienium.txt"+"\n"+"C:\\Users\\klaus\\Desktop\\Study\\testing.txt");
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("selienium.txt") && driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("testing.txt"))
{
			System.out.println("uploaded");
		}
		else {
			System.out.println("not uploaded");
		}
		
	}}