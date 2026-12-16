
package Tests;

import Base.BaseTest;
import Pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class RegisterPageTest extends BaseTest {

    // Qeydiyyat səhifəsinin açılması
    @Test(groups = {"ui", "smoke"})
    public void openRegisterPageTest() {

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.closeLanguagePopup();
        registerPage.closeCookieAccept();
        registerPage.clickJoinButton();

        Assert.assertTrue(
                driver.getPageSource().contains("RegisterModel_CustomerFirstName"),
                "Qeydiyyat formu açılmadı"
        );
    }

    // Şifrə şərtlərinin görünməsi
    @Test(groups = {"ui", "regression"})
    public void passwordRequirementsDisplayedTest() {

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.closeLanguagePopup();
        registerPage.closeCookieAccept();
        registerPage.clickJoinButton();

        registerPage.enterPasswordInput("Test12345");

        Assert.assertTrue(
                registerPage.isUppercaseRequirementDisplayed(),
                "Böyük hərf şərti görünmür"
        );

        Assert.assertTrue(
                registerPage.isLowercaseRequirementDisplayed(),
                "Kiçik hərf şərti görünmür"
        );

        Assert.assertTrue(
                registerPage.isNumberRequirementDisplayed(),
                "Rəqəm şərti görünmür"
        );

        Assert.assertTrue(
                registerPage.isLengthRequirementDisplayed(),
                "Uzunluq şərti görünmür"
        );
    }

    // Gender - Qadın
    @Test(groups = {"ui", "regression"})
    public void selectFemaleTest() {

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.closeLanguagePopup();
        registerPage.closeCookieAccept();
        registerPage.clickJoinButton();

        registerPage.selectFemaleButton();

        Assert.assertTrue(
                registerPage.isFemaleSelected(),
                "Qadın seçimi edilmədi"
        );
    }

    // Gender - Kişi
    @Test(groups = {"ui", "regression"})
    public void selectMaleTest() {

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.closeLanguagePopup();
        registerPage.closeCookieAccept();
        registerPage.clickJoinButton();

        registerPage.selectMaleButton();

        Assert.assertTrue(
                registerPage.isMaleSelected(),
                "Kişi seçimi edilmədi"
        );
    }

    // Gender - Bildirmək istəmirəm
    @Test(groups = {"ui", "regression"})
    public void selectNotSpecifyTest() {

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.closeLanguagePopup();
        registerPage.closeCookieAccept();
        registerPage.clickJoinButton();

        registerPage.selectGenderNobutton();

        Assert.assertTrue(
                registerPage.isNotSpecifySelected(),
                "Bildirmək istəmirəm seçimi edilmədi"
        );
    }

    // Şifrə üçün test datası
    @DataProvider(name = "passwordData")
    public Object[][] passwordData() {

        return new Object[][]{
                {"test12345"},        // Böyük hərf yoxdur
                {"TEST12345"},        // Kiçik hərf yoxdur
                {"Testtest"},         // Rəqəm yoxdur
                {"Tes1a"},            // 8 simvoldan az
                {"Test12345678901"},  // 15 simvoldan çox
                {"Test12345"}         // Düzgün şifrə
        };
    }

    // Şifrə testləri
    @Test(
            dataProvider = "passwordData",
            groups = {"ui", "regression"}
    )
    public void passwordValidationTest(String password) {

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.closeLanguagePopup();
        registerPage.closeCookieAccept();
        registerPage.clickJoinButton();

        registerPage.enterPasswordInput(password);

        // Şifrə qaydalarının ekranda göründüyünü yoxlayır
        Assert.assertTrue(
                registerPage.isUppercaseRequirementDisplayed(),
                "Böyük hərf şərti görünmür"
        );

        Assert.assertTrue(
                registerPage.isLowercaseRequirementDisplayed(),
                "Kiçik hərf şərti görünmür"
        );

        Assert.assertTrue(
                registerPage.isNumberRequirementDisplayed(),
                "Rəqəm şərti görünmür"
        );

        Assert.assertTrue(
                registerPage.isLengthRequirementDisplayed(),
                "Uzunluq şərti görünmür"
        );
    }

    // Checkbox testləri
    @Test(groups = {"ui", "regression"})
    public void registrationCheckboxTest() {

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.closeLanguagePopup();
        registerPage.closeCookieAccept();
        registerPage.clickJoinButton();

        registerPage.selectMarketingCheckbox();
        registerPage.selectPersonalDataCheckbox();

        Assert.assertTrue(
                registerPage.isMarketingSelected(),
                "Marketing checkbox seçilmədi"
        );

        Assert.assertTrue(
                registerPage.isPersonalDataSelected(),
                "Personal data checkbox seçilmədi"
        );
    }
}
