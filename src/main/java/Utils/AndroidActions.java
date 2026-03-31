package Utils;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

public class AndroidActions  extends AppiumUtils {

    WebDriver driver ;

     public AndroidActions(AndroidDriver driver){
//         super(driver);
         this.driver  = driver ;
     }

    public void LongPressGesture (WebElement element) {
        ((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId()
        ));

    }

    public void scrolltoEnd(){
        // no prior idea
        boolean canScrollMore;
        do {
            canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
                    "left", 100, "top", 100, "width", 200, "height", 200,
                    "direction", "down",
                    "percent", 1.0
            ));
        }while(canScrollMore);
    }

        public void scrollToText(String text) {

            driver.findElement(
                    AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"" +text+ "\"));"));

        }


    public void SwipeImage(WebElement firstImage , String direction ) {

        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture",
                ImmutableMap.of( "elementId", ((RemoteWebElement) firstImage).getId() ,
                        "direction", "left",
                        "percent", 0.75
                ));
    }

//    public Double getFormatAmount(String totalAmount) {
//        totalAmount = totalAmount.replaceAll("[$,]", "").trim();
//        Double total  = Double.parseDouble(totalAmount);
//        return total;
//
//
//    }

//    public void sum(int number) {
//
//	 int result  = number + 3 ;
//
//  }




    }
