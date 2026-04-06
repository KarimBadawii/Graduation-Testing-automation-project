package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(css = "body > main:nth-child(4) > section:nth-child(2) > form:nth-child(5) > p:nth-child(5)")
    private WebElement errorMessage;
    @FindBy(xpath = "//p[contains(text(),'البريد الإلكتروني مطلوب')]")
    private WebElement valMessage1;
    @FindBy(xpath = "//p[contains(text(),'كلمة المرور مطلوبة')]")
    private WebElement valMessage2;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOf(emailInput)).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOf(passwordInput)).sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
    }
    public String getValErrorMessage1() {
        return wait.until(ExpectedConditions.visibilityOf(valMessage1)).getText();
    }
    public String getValErrorMessage2() {
        return wait.until(ExpectedConditions.visibilityOf(valMessage2)).getText();
    }
}
