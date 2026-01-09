
package MultipleFrames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;

public class MultipleFramesTestDemo {
    public WebDriver driver1;


    public WebDriver driver;
	@Test
	public void Frames() throws  Exception {
		driver1=Helper.startBrowser("Chrome");
		driver1.navigate().to("file:///C:/MultipleFrames/Page2.html");
		
		Reusability.capturedSceenShot(driver1, "1. Launch the Application.");
		
		int totalframes = driver1.findElements(By.tagName("iframe")).size();
		System.out.println("number of frames: "+totalframes);
		
		driver1.switchTo().frame("EasyCalclations");
		driver1.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		driver1.manage().window().maximize();
		driver1.findElement(By.id("log_email")).sendKeys("9740673180");
		driver1.findElement(By.id("log_password")).sendKeys("raghuBN@123");
		driver1.findElement(By.xpath("//input[@name='log_submit']")).click();
		Reusability.capturedSceenShot(driver1, "2. Launch the Application.");
		
		driver1.navigate().to("file:///C:/MultipleFrames/Page2.html");
		Thread.sleep(5000);
		driver1.findElement(By.xpath("/html/body/a")).click();
		
		driver1.navigate().to("https://www.selenium.dev/");
		driver1.findElement(By.xpath("//span[normalize-space()='Documentation']")).click();
		Thread.sleep(5000);
		driver1.navigate().to("file:///C:/MultipleFrames/Page2.html");
		
		driver1.switchTo().frame("PracticeAutomation");
		driver1.get("https://practicetestautomation.com/practice-test-login/");
		driver1.findElement(By.xpath("/html/body")).click();
		Thread.sleep(5000);
		driver1.findElement(By.id("username")).sendKeys("student");
		driver1.findElement(By.name("password")).sendKeys("Password123");
		driver1.findElement(By.xpath("//button[@id='submit']")).click();
		Reusability.capturedSceenShot(driver1, "3. Close Application.");
		
		driver1.quit();


		
		
		
    }
}




