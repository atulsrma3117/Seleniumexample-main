package day22;

import java.security.PublicKey;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class pobjectmodel {
WebDriver driver;
	pobjectmodel(WebDriver driver)
	{
		this.driver = driver;
	}
	
	By user = By.xpath("//input[@placeholder='Username']");
	By   pass 	=By.xpath("//input[@placeholder='Password']");
	By  login 	=By.xpath("//button[normalize-space()='Login']");
	
	public void username(String users)
	{
		driver.findElement(user).sendKeys(users);
	}
	

	public void password(String passs)
	{
		driver.findElement(pass).sendKeys(passs);
	}
	

	public void click()
	{
		driver.findElement(login).click();
	}
	}
