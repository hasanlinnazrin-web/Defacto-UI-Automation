package Pages;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Language popup
    @FindBy(css = ".language-change-popup__primary-button")
    private WebElement languagePopupButton;

    // Cookie popup
    @FindBy(xpath = "//a[@href='javascript:' and contains(text(), 'Hamısına İcazə Ver')]")
    private WebElement cookieAcceptButton;

    // Login button
    @FindBy(xpath = "//a[@href='/Login']")
    private WebElement loginButton;

    // Email / Phone
    @FindBy(name = "EmailPhoneInput")
    private WebElement emailOrPhoneInput;

    // Password login button
    @FindBy(id = "SignInWithPasswordButton")
    private WebElement passwordButton;

    // Password input
    @FindBy(id = "LoginModel_Password")
    private WebElement passwordInput;

    // Login submit button
    @FindBy(id = "LoginBtn")
    private WebElement girisetButton;


    public LoginPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        PageFactory.initElements(driver, this);
    }


    // Language popup bağlamaq
    public void closeLanguagePopup() {

        try {

            WebDriverWait shortWait =
                    new WebDriverWait(driver, Duration.ofSeconds(5));

            shortWait.until(
                    ExpectedConditions.elementToBeClickable(languagePopupButton)
            ).click();

            shortWait.until(
                    ExpectedConditions.invisibilityOf(languagePopupButton)
            );

            System.out.println("Language popup bağlandı.");

        } catch (TimeoutException e) {

            System.out.println("Language modal görünmədi.");
        }
    }


    // Cookie qəbul etmək
    public void closeCookieAccept() {

        try {

            WebDriverWait shortWait =
                    new WebDriverWait(driver, Duration.ofSeconds(5));

            shortWait.until(
                    ExpectedConditions.elementToBeClickable(cookieAcceptButton)
            ).click();

            shortWait.until(
                    ExpectedConditions.invisibilityOf(cookieAcceptButton)
            );

            System.out.println("Cookie qəbul edildi.");

        } catch (TimeoutException e) {

            System.out.println("Cookie modal görünmədi.");
        }
    }


    // Login səhifəsinə keçmək
    public void clickLoginButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();

        System.out.println("Login səhifəsi açıldı.");
    }


    // Email və ya telefon daxil etmək
    public void enterEmailOrPhone(String emailOrPhone) {

        wait.until(
                ExpectedConditions.visibilityOf(emailOrPhoneInput)
        ).sendKeys(emailOrPhone);

        System.out.println("Email daxil edildi.");
    }


    // Şifrə ilə giriş seçmək
    public void clickPasswordButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(passwordButton)
        ).click();

        System.out.println("Password button klik edildi.");

        System.out.println(
                "Window handles: " + driver.getWindowHandles()
        );

        System.out.println(
                "Current URL: " + driver.getCurrentUrl()
        );
    }


    // Şifrə daxil etmək
    public void enterPassword(String password) {

        System.out.println("Şifrə sahəsi axtarılır...");

        wait.until(
                ExpectedConditions.visibilityOf(passwordInput)
        ).sendKeys(password);

        System.out.println("Şifrə daxil edildi.");
    }


    // Giriş düyməsinə klik etmək
    public void clickGirisEtButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(girisetButton)
        ).click();

        System.out.println("Giriş düyməsinə klik edildi.");
    }


    // Login nəticəsini yoxlamaq
    public boolean isLoginSuccessful() {

        try {

            wait.until(
                    ExpectedConditions.not(
                            ExpectedConditions.urlContains("/Login")
                    )
            );

            System.out.println(
                    "Current URL: " + driver.getCurrentUrl()
            );

            return true;

        } catch (TimeoutException e) {

            System.out.println("Login uğursuz oldu.");

            System.out.println(
                    "Current URL: " + driver.getCurrentUrl()
            );

            return false;
        }
    }
}