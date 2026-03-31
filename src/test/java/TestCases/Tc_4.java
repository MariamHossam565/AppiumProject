package TestCases;

import PageObject.CartPage;
import PageObject.FormPage;
import PageObject.ProductCatalogue;
import TestUtils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class Tc_4 extends BaseTest {

    @SuppressWarnings("unchecked")
	@Test(dataProvider = "getData")
	public void cart(HashMap<String , String> input) throws InterruptedException {

		FormPage formpage = new FormPage(driver);
        formpage.setNameFields(input.get("name"));
		formpage.setGender(input.get("Gender"));
		formpage.setCountrySelection(input.get("Counrty"));

		ProductCatalogue item = formpage.SubmitButton() ;
		item.catalogue("Jordan 6 Rings");
        item.addItemToCartByIndex(0);
		item.addItemToCartByIndex(0);

		CartPage sum = item.goToCartPage();
		double totalll  = sum.SumPrices();
		double displayFormat =sum.TotalAmount();
        Assert.assertEquals(totalll ,displayFormat );
        sum.TermsAndConditios();
		sum.SubmitOrder();

	}

	@DataProvider
	public Object[][] getData() throws IOException {

//		AppiumUtils utils = new AppiumUtils();

		List<HashMap<String, String>> data = getJsonData("C:\\Users\\Randa Khaled\\IdeaProjects\\AppiumProject\\src\\main\\java\\TestData\\Data\\Data.json");

		//		return new Object[][]{{"mariam","Female","Argentina"}} ;
		return new Object[][]{{data.get(0)}} ;

	}

}