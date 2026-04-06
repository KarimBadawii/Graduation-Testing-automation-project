package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class SignupPage extends BasePage {

    @FindBy(name = "name")
    private WebElement nameInput;

    @FindBy(name = "email")
    private WebElement emailInput;

    // Use a robust locator that doesn't rely on dynamically generated IDs
    @FindBy(css = "button[role='combobox']")
    private List<WebElement> allDropdowns;
    
    @FindBy(id = "phone")
    private WebElement phoneInput;

    @FindBy(id = "password")
    private WebElement passwordInput;
    
    @FindBy(id = "confirm_password")
    private WebElement confirmPasswordInput;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement signupButton;

    @FindBy(xpath = "//p[contains(text(), 'الاسم مطلوب')]")
    private WebElement usernameRequiredError;

    @FindBy(css = "#terms")
    private WebElement termsCheckbox;


    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public void fillFormExceptName(String email, String countryValue, String governmentValue, String genderValue, String phone, String password) {
        wait.until(ExpectedConditions.visibilityOf(emailInput)).sendKeys(email);

        wait.until(ExpectedConditions.visibilityOfAllElements(allDropdowns));

        wait.until(ExpectedConditions.elementToBeClickable(allDropdowns.get(0))).click();
        WebElement countryOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), '" + countryValue + "')] | //div[@role='option'][contains(text(), '" + countryValue + "')]")));
        countryOption.click();

        wait.until(ExpectedConditions.elementToBeClickable(allDropdowns.get(1))).click();
        WebElement governmentOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), '" + governmentValue + "')] | //div[@role='option'][contains(text(), '" + governmentValue + "')]")));
        governmentOption.click();

        wait.until(ExpectedConditions.elementToBeClickable(allDropdowns.get(2))).click();
        WebElement genderOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']//span[contains(text(), '" + genderValue + "')] | //div[@role='option'][contains(text(), '" + genderValue + "')]")));
        genderOption.click();

        wait.until(ExpectedConditions.visibilityOf(phoneInput)).sendKeys(phone);
        wait.until(ExpectedConditions.visibilityOf(passwordInput)).sendKeys(password);
        wait.until(ExpectedConditions.visibilityOf(confirmPasswordInput)).sendKeys(password);

//        wait.until(ExpectedConditions.visibilityOf(termsCheckbox)).click();
    }

    public void clickTermsCheckbox() {
        wait.until(ExpectedConditions.elementToBeClickable(termsCheckbox)).click();
    }

    public void clickSignup() {
        wait.until(ExpectedConditions.elementToBeClickable(signupButton)).click();
    }

    public boolean isUsernameRequiredErrorDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(usernameRequiredError)).isDisplayed();
    }
}
