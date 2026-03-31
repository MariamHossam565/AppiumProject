package PageObject;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class FormPage extends AndroidActions {

    AndroidDriver driver ;
    public FormPage(AndroidDriver driver){
      super(driver);
      this.driver =  driver ;
      PageFactory.initElements(new AppiumFieldDecorator(driver), this);

    }

    //Locator
     @AndroidFindBy(id = "com.androidsample.generalstore:id/nameField")
    private WebElement NameField ;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/radioFemale" )
    private WebElement  femaleOption ;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/radioMale" )
    private WebElement  maleOption ;

    @AndroidFindBy(className = "android.widget.Spinner")
    private WebElement countrySelection ;

    @AndroidFindBy(className = "android.widget.Button")
    private WebElement shopButton ;


    public void setNameFields(String name){

        NameField.sendKeys(name);
    }

    public void setGender(String gender){
        if(gender.contains("female"))
            femaleOption.click();
            else
            maleOption.click();

    }

  public void setCountrySelection(String countryName){

        countrySelection.click();
        scrollToText(countryName);
        driver.findElement(By.xpath("//android.widget.TextView[@text = '"+countryName+"']")).click();

  }

  public ProductCatalogue SubmitButton() {
        shopButton.click();
        return new ProductCatalogue(driver);
  }


}





