package TestUtils;

import Utils.AppiumUtils;
import com.fasterxml.jackson.databind.annotation.JsonAppend;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class BaseTest  extends AppiumUtils {

	public AndroidDriver driver;
	public AppiumDriverLocalService service;

	
	@BeforeClass
	public void configureAppium() throws IOException {

		Properties prop = new Properties();
        FileInputStream file = new FileInputStream("C:\\Users\\Randa Khaled\\IdeaProjects\\AppiumProject\\src\\main\\resources\\data.properties");
        prop.load(file);
        String ipAddress = prop.getProperty("ipAddress");
        String port = prop.getProperty("port");
        service = startAppiumServer(ipAddress , Integer.parseInt(port));


		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName(prop.getProperty("AndroidDeviceName"));   //emulator
		options.setCapability("appium:chromedriverAutodownload", true);
		options.setAutomationName("UiAutomator2");
		options.setApp("C:\\Users\\Randa Khaled\\eclipse-workspace\\Appium\\src\\test\\java\\resources\\General-Store.apk");
		
		driver = new AndroidDriver((service.getUrl()),options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	}

}



//@AfterClass
//public void DearDown() {
//	
//	driver.quit();
//	service.stop();
//	
//}
//
//
//
//Appium --allow-cors

