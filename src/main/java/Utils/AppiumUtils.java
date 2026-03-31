package Utils;

import com.fasterxml.jackson.core.type.TypeReference;
import io.appium.java_client.AppiumDriver;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import org.apache.commons.io.FileUtils;


public abstract class AppiumUtils {

//    AndroidDriver driver;
//    public AppiumUtils(AndroidDriver driver){
//
//        this.driver = driver ;
//
//    }

//    public AppiumUtils() {
//    }
//
//    public void setDriver(AndroidDriver driver){
//        this.driver = driver;
//    }


    public void WaitToElementToAppear(WebElement ele , AppiumDriver appiumDriver){

        WebDriverWait wait = new  WebDriverWait(appiumDriver, Duration.ofSeconds(5));
	    wait.until(ExpectedConditions.attributeContains(ele, "text", "Cart"));

    }

    public Double getFormatAmount(String totalAmount) {
        totalAmount = totalAmount.replaceAll("[$,]", "").trim();
        Double total  = Double.parseDouble(totalAmount);
        return total;


    }

    //			to open Appium server

    public AppiumDriverLocalService service;

	public AppiumDriverLocalService startAppiumServer(String ipAddress , int port){
		service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\Randa Khaled\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress(ipAddress).usingPort(port).build();

		service.start();
        return service;
	}


    public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {

        String jsonContent = FileUtils.readFileToString(new File(jsonFilePath), StandardCharsets.UTF_8);

        ObjectMapper mapper = new ObjectMapper();

        List<HashMap<String, String>> data = mapper.readValue(
                jsonContent,
                new TypeReference<List<HashMap<String, String>>>() {}
        );
        return data;
    }

    public String getScreesnshot(String testCaseName , AppiumDriver driver) throws IOException {

       File File =  driver.getScreenshotAs(OutputType.FILE);
       String destinationFile = System.getProperty("user.dir")+"//reports"+ testCaseName + ".png";
       FileUtils.copyFile(File, new File(destinationFile));
       // 1- capture screenshot and place in folder             2- extent report pick file and attach to report
        return destinationFile;
    }


}
