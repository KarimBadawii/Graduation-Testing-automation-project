package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    @FindBy(xpath = "//a[contains(text(),'حساب جديد')]")
    private WebElement joinUsButton;

    @FindBy(xpath = "//a[contains(text(),'تسجيل الدخول')]")
    private WebElement loginButton;

    @FindBy(css = "input[placeholder='بحث عن الدورات التدريبية']")
    private WebElement searchInput ;

    @FindBy(css = ".text-3xl.font-semibold.text-white")
    private WebElement title ;

    @FindBy(css = "span[class='text-secondary font-medium']")
    private WebElement searchMenu;

    @FindBy(css = "a[class='font-light']")
    private WebElement allCoursesButton;

    @FindBy(xpath = "//span[contains(text(),'الذكاء الاصطناعي وعلوم البيانات')]")
    private WebElement content;

    @FindBy(xpath = "//h1")
    private WebElement header;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickJoinUs() {
        wait.until(ExpectedConditions.elementToBeClickable(joinUsButton)).click();
    }
    public String getCuurentUrl() {
        wait.until(ExpectedConditions.urlContains("register"));
        return driver.getCurrentUrl();
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public void search(String keyword) {
        wait.until(ExpectedConditions.visibilityOf(searchInput)).sendKeys(keyword);
        searchInput.click();

        wait.until(ExpectedConditions.elementToBeClickable(searchMenu)).click();
    }

    public String getTitle() {
        wait.until(ExpectedConditions.visibilityOf(title));
        return title.getText();
    }

    public void goToAllCourses() {
        wait.until(ExpectedConditions.elementToBeClickable(allCoursesButton)).click();
    }

    public void clickCourse(){
        wait.until(ExpectedConditions.elementToBeClickable(content)).click();
    }
}