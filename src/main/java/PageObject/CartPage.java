package PageObject;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AndroidActions {

    WebDriver driver ;
    public  CartPage(WebDriver driver){
        super((AndroidDriver) driver);
        this.driver = driver ;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);

    }

   // locators
    @AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
    private List<WebElement> Prices ;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/totalAmountLbl")
    private WebElement TotalSum ;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/termsButton")
    private WebElement terms ;

    @AndroidFindBy(id = "android:id/button1")
    private WebElement acceptButton;

    @AndroidFindBy(className = "android.widget.CheckBox")
    private WebElement CheckBox ;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
    private WebElement Proceed ;


    public double SumPrices(){

        int  Count = Prices.size();
	    double TotalSum = 0 ;
	    for(int i = 0 ; i < Count ; i++) {

	    String totalAmount = Prices.get(i).getText().replace("$", "").trim();       // to remove $
	     Double total  = Double.parseDouble(totalAmount);
         TotalSum = TotalSum + total ;    // 0 + 160.97

	    }
        return TotalSum;

    }
     // Anthor way to get prices
//    public void GetTotalPrices(){
//        String TotalAmountParchase = TotalSum.getText();
//  //      Double result = getFormatAmount(TotalAmountParchase);
//
//
//    }

   public double TotalAmount(){

      return getFormatAmount(TotalSum.getText());

   }

  public void TermsAndConditios(){

      LongPressGesture(terms);
      acceptButton.click();
  }

  public void SubmitOrder(){
      CheckBox.click();
      Proceed.click();
  }


}
