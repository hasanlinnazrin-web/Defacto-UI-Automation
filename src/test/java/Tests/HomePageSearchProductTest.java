package Tests;

import Base.BaseTest;
import Pages.HomePageSearchProduct;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageSearchProductTest extends BaseTest {

    @Test(groups = {"ui", "smoke"})
    public void searchProductTest() {

        HomePageSearchProduct homePage = new HomePageSearchProduct(driver);
        homePage.searchProduct("ayaqqabi");

        Assert.assertTrue(
                homePage.isSearchResultDisplayed(),
                "Axtarış nəticələri göstərilmədi!"
        );
    }
}