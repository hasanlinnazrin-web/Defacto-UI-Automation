package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

    @Test(groups = {"ui", "smoke"})
    public void loginWithEmailAndPassword() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.closeLanguagePopup();
        loginPage.closeCookieAccept();

        loginPage.clickLoginButton();

        loginPage.enterEmailOrPhone("nnazrin.aliyeva@gmail.com");

        loginPage.clickPasswordButton();

        loginPage.enterPassword("Bdu123456");

        loginPage.clickGirisEtButton();

        // Login uğurlu olmalıdır
        Assert.assertTrue(
                loginPage.isLoginSuccessful(),
                "Login uğursuz oldu!"
        );
    }

    @Test(groups = {"ui", "negative"})
    public void loginWithWrongEmailAndPassword() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.closeLanguagePopup();
        loginPage.closeCookieAccept();

        loginPage.clickLoginButton();

        loginPage.enterEmailOrPhone("wrong@gmail.com");

        loginPage.clickPasswordButton();

        loginPage.enterPassword("wrong123");

        loginPage.clickGirisEtButton();

        // Login uğursuz olmalıdır
        Assert.assertFalse(
                loginPage.isLoginSuccessful(),
                "Səhv məlumatlarla login uğurlu oldu!"
        );
    }
}