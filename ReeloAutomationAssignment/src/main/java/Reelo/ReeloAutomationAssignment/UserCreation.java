package Reelo.ReeloAutomationAssignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UserCreation {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		// Creating new User and login

		driver.get("dev.reelo.io");

		driver.findElement(By.xpath("//span[text()='Sign up']")).click();

		driver.findElement(By.id("name")).sendKeys("Saksham Jauhari");

		driver.findElement(By.name("email")).sendKeys("bethetitans23@gmail.com");

		driver.findElement(By.cssSelector("input#number")).sendKeys("9569059943");

		driver.findElement(By.xpath("//input[@placeholder='Create a safe password']")).sendKeys("@Saksham1234");

		driver.findElement(By.className("button-text")).click();

	}

}
