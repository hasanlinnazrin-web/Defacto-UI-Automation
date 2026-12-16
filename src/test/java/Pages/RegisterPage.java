
package Pages;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Dil popup
    @FindBy(css = ".language-change-popup__primary-button")
    private WebElement languagePopupButton;

    // Cookie icazəsi
    @FindBy(xpath = "//a[@href='javascript:' and contains(text(), 'Hamısına İcazə Ver')]")
    private WebElement cookieAcceptButton;

    // Login düyməsi
    @FindBy(name = "Giriş")
    private WebElement loginButton;

    // Üzv Ol düyməsi
    @FindBy(xpath = "//a[@href='javascript:' and contains(text(), 'ÜZV OL')]")
    private WebElement RegisterButton;

    // Ad inputu
    @FindBy(id = "RegisterModel_CustomerFirstName")
    private WebElement FirstNameInput;

    // Soyad inputu
    @FindBy(id = "RegisterModel_CustomerLastName")
    private WebElement LastNameInput;

    // E-poçt inputu
    @FindBy(id = "RegisterModel_CustomerEmail")
    private WebElement EmailInput;

    // Telefon inputu
    @FindBy(id = "RegisterModel_CustomerMobilePhone")
    private WebElement MobileInput;

    // Şifrə inputu
    @FindBy(id = "RegisterModel_CustomerPassword")
    private WebElement PasswordInput;

    // Şifrə şərtləri
    @FindBy(xpath = "//div[contains(@class,'passwordMultipleRegex1') and contains(.,'Ən az bir böyük hərf')]")
    private WebElement uppercaseLetter;

    @FindBy(xpath = "//div[contains(@class,'passwordMultipleRegex2') and contains(.,'Ən az bir kiçik hərf')]")
    private WebElement lowercaseRequirement;

    @FindBy(xpath = "//div[contains(@class,'passwordMultipleRegex3') and contains(.,'Ən az bir rəqəm')]")
    private WebElement numberRequirement;

    @FindBy(xpath = "//div[contains(@class,'passwordMultipleRegex4') and contains(.,'8-15 arası simvol')]")
    private WebElement lengthRequirement;

    // Doğum tarixi
    @FindBy(id = "CustomerModel_CustomerBirthDateDay")
    private WebElement DayInput;

    @FindBy(id = "CustomerModel_CustomerBirthDateMonth")
    private WebElement MonthInput;

    @FindBy(id = "CustomerModel_CustomerBirthDateYear")
    private WebElement YearInput;

    // Gender
    @FindBy(id = "CustomerGenderFemale")
    private WebElement FemaleButton;

    @FindBy(id = "CustomerGenderMale")
    private WebElement MaleButton;

    @FindBy(id = "CustomerGenderNotSet")
    private WebElement GenderNobutton;

    // Üzvlük şərtləri
    @FindBy(id = "RegisterModel_CustomerIsApprovedContract")
    private WebElement marketingCheckbox;

    @FindBy(id = "RegisterModel_ExplicitConsentText")
    private WebElement personalDataCheckbox;

    // Qeydiyyat buttonu
    @FindBy(id = "RegisterBtn")
    private WebElement SubmitButton;


    // Constructor
    public RegisterPage(WebDriver driver) {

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



    // Üzv Ol səhifəsini açmaq
    public void clickJoinButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(RegisterButton)
        ).click();
    }


    // Şəxsi məlumatlar
    public void enterFirstName(String name) {
        FirstNameInput.sendKeys(name);
    }

    public void enterLastNameInput(String lastname) {
        LastNameInput.sendKeys(lastname);
    }

    public void enterEmailInput(String email) {
        EmailInput.sendKeys(email);
    }

    public void enterMobileInput(String mobile) {
        MobileInput.sendKeys(mobile);
    }

    public void enterPasswordInput(String password) {
        PasswordInput.sendKeys(password);
    }


    // Şifrə şərtlərinin yoxlanılması
    public boolean isUppercaseRequirementDisplayed() {
        return uppercaseLetter.isDisplayed();
    }

    public boolean isLowercaseRequirementDisplayed() {
        return lowercaseRequirement.isDisplayed();
    }

    public boolean isNumberRequirementDisplayed() {
        return numberRequirement.isDisplayed();
    }

    public boolean isLengthRequirementDisplayed() {
        return lengthRequirement.isDisplayed();
    }


    // Doğum tarixi
    public void selectDayInput(String day) {
        new Select(DayInput).selectByVisibleText(day);
    }

    public void selectMonth(String month) {
        new Select(MonthInput).selectByVisibleText(month);
    }

    public void selectYear(String year) {
        new Select(YearInput).selectByVisibleText(year);
    }


    // Gender
    public void selectFemaleButton() {
        FemaleButton.click();
    }

    public void selectMaleButton() {
        MaleButton.click();
    }

    public void selectGenderNobutton() {
        GenderNobutton.click();
    }


    // Checkbox
    public void selectMarketingCheckbox() {

        if (!marketingCheckbox.isSelected()) {
            marketingCheckbox.click();
        }
    }

    public void selectPersonalDataCheckbox() {

        if (!personalDataCheckbox.isSelected()) {
            personalDataCheckbox.click();
        }
    }


    // Submit
    public void clickSubmitButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(SubmitButton)
        ).click();
    }


    // Yoxlamalar
    public boolean isFemaleSelected() {
        return FemaleButton.isSelected();
    }

    public boolean isMaleSelected() {
        return MaleButton.isSelected();
    }

    public boolean isNotSpecifySelected() {
        return GenderNobutton.isSelected();
    }

    public boolean isMarketingSelected() {
        return marketingCheckbox.isSelected();
    }

    public boolean isPersonalDataSelected() {
        return personalDataCheckbox.isSelected();
    }
}
