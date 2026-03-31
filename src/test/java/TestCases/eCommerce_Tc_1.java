package TestCases;

import TestUtils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;


public class eCommerce_Tc_1 extends BaseTest {


	@BeforeMethod
	public void goToMain() throws InterruptedException {
		driver.terminateApp("com.androidsample.generalstore");
		driver.activateApp("com.androidsample.generalstore");
		Thread.sleep(6000);

	}


	@Test
	public void FillForm_ErrorValidation() throws InterruptedException {
//		Thread.sleep(3000);
//		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Mariam Hossam");
		driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		driver.findElement(By.className("android.widget.Spinner")).click();

		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Argentina\"))"));
		driver.findElement(By.xpath("//android.widget.TextView[@text = 'Argentina']")).click();
		driver.findElement(By.className("android.widget.Button")).click();
		String ErrorMessage = 	driver.findElement(By.xpath("//android.widget.Toast[1]")).getText();
		Assert.assertEquals(ErrorMessage, "Please  your name");
		//enter
	}

	@Test
	public void FillForm_PostiveFlow() throws InterruptedException {
//		Thread.sleep(3000);
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Mariam Hossam");
		driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		driver.findElement(By.className("android.widget.Spinner")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Argentina\"))"));
		driver.findElement(By.xpath("//android.widget.TextView[@text = 'Argentina']")).click();
		driver.findElement(By.className("android.widget.Button")).click();
		Assert.assertTrue(driver.findElements(By.xpath("//android.widget.Toast[1]")).size()<1);

	}
	
	
}
