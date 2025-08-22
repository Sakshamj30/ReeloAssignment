package Reelo.ReeloAutomationAssignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class CampaignCreation {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		// Creating new User and login
		driver.get("https://dev.reelo.io/login");

		driver.findElement(By.xpath("//span[text()='Login with OTP instead']")).click();

		driver.findElement(By.cssSelector("input#number")).sendKeys("9569059943");

		driver.findElement(By.xpath("//span[text()='Send OTP']")).click();

		// OTP - Manual Intervention

		Thread.sleep(50000);

		driver.findElement(By.xpath("//span[text()='Campaigns']")).click();

		// div/h5[text()="Onam Specials (26th Aug)"]'

		driver.findElement(By.xpath("//div/h5[text()='Onam Specials (26th Aug)']")).click();

		driver.findElement(By.xpath("//button[text()='Okay']")).click();

		driver.findElement(By.xpath("//div/h4[text()='Celebrate Onam, Celebrate Togetherness']")).click();

		driver.findElement(By.xpath("//span[text()='Customise and Send']")).click();

		driver.findElement(By.xpath("//div[@class='channel channel-selected']")).click();

		driver.findElement(By.xpath("//button[text()='Next']")).click();

		driver.findElement(By.xpath("//input[@placeholder='Enter Title']")).clear();

		driver.findElement(By.xpath("//input[@placeholder='Enter Title']")).sendKeys("saksham celebrations");

		driver.findElement(By.xpath("//button[text()='Next']")).click();
		
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Next']")).click();
		
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Next']")).click();
		
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[text()='Enjoy! This Onam']")).clear();

		driver.findElement(By.xpath("//span[@contenteditable='true'][1]")).sendKeys("Enjoy! This Diwali");

		driver.findElement(By.xpath("//button[text()='Next']")).click();

		driver.findElement(By.xpath("//span[text()='Test campaign']")).click();

		driver.findElement(By.xpath("//button[text()='Save and exit']")).click();

	}

}
