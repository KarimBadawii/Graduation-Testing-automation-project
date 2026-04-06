package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CoursesPage extends BasePage {


    @FindBy(xpath = "//body/div/main/div/section/div[1]")
    private WebElement courseCard;

    @FindBy(css = "img[alt='Power BI for Data Analysis']")
    private WebElement firstCourseImage;

    @FindBy(xpath = "//h3[normalize-space()='Power BI for Data Analysis']")
    private WebElement firstCourseTitle;

    @FindBy(xpath = "//h6[normalize-space()='With Mahmoud Serag']")
    private WebElement firstInstructorName;

    @FindBy(xpath = "//section//div[1]//div[2]//button[1]")
    private WebElement firstSubscribeButton;

    public CoursesPage(WebDriver driver) {
        super(driver);
    }

    public void clickCourse() {
        wait.until(ExpectedConditions.visibilityOfAllElements(courseCard));
        courseCard.click();
    }


    public boolean isCourseImageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(firstCourseImage)).isDisplayed();
    }

    public boolean isCourseTitleDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(firstCourseTitle)).isDisplayed();
    }

    public boolean isInstructorNameDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(firstInstructorName)).isDisplayed();
    }

    public boolean isSubscribeButtonDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(firstSubscribeButton)).isDisplayed();
    }
}
