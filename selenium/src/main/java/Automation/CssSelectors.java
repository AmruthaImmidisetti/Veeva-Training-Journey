package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectors {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.saucedemo.com/");

		WebElement firstName = 
				driver.findElement(By.cssSelector("#user-name"));

		WebElement password = 
				driver.findElement(By.cssSelector("#password"));

		WebElement login = 
				driver.findElement(By.cssSelector("#login-button"));

		System.out.println("Username displayed: " 
				+ firstName.isDisplayed());

		System.out.println("Password displayed: " 
				+ password.isDisplayed());

		System.out.println("Login enabled: " 
				+ login.isEnabled());

		driver.quit();
	}
}