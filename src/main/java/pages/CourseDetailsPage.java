package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CourseDetailsPage extends BasePage {

    @FindBy(css = "")
    private WebElement coursePage;

    @FindBy(xpath = "//h3[contains(text(), 'حول الدورة التدريبية')]")
    private WebElement aboutCourseSection;

    public CourseDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAboutCourseSectionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(aboutCourseSection)).isDisplayed();
    }

    public boolean isCourseDetailsPageOpened() {
        return wait.until(ExpectedConditions.urlContains("courses"));
    }

}
