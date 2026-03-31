package PageObject;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductCatalogue extends AndroidActions {

    WebDriver driver ;
    public ProductCatalogue(AndroidDriver driver){
        super(driver);
        this.driver = driver ;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);

    }

    //Locators
   @AndroidFindBy(xpath = "//android.widget.TextView[@text='ADD TO CART']")
   private List<WebElement> addToCart ;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/appbar_btn_cart")
    private WebElement cart;


  public void catalogue(String product){
      scrollToText(product);

  }

 public void addItemToCartByIndex(int Index){

   addToCart.get(Index).click();

 }

    public CartPage goToCartPage() {

        cart.click();
        return new CartPage(driver);
    }


}
