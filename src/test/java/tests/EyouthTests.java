package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

import java.util.Set;

public class EyouthTests extends BaseTest {

    @Test(description = "Test Case #1: Search with a valid keyword")
    public void testSearchWithValidKeyword() {
        HomePage homePage = new HomePage(driver);
        String keyword = "كيف تنضم إلى البنك";
        homePage.search(keyword);
        String s = homePage.getTitle();
        System.out.println("Actual search result title is: " + s); // Added for debugging
        Assert.assertTrue(s.contains(keyword), "Page title does not contain the searched keyword. Actual title: " + s);
    }

    @Test(description = "Test Case #2: Open course details")
    public void testOpenCourseDetails() {
        HomePage homePage = new HomePage(driver);
        homePage.goToAllCourses();
        homePage.clickCourse();
        
        CoursesPage coursesPage = new CoursesPage(driver);
        coursesPage.clickCourse();
        
        CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver);
        Assert.assertTrue(courseDetailsPage.isCourseDetailsPageOpened(), "Course details page is not opened");
        Assert.assertTrue(courseDetailsPage.isAboutCourseSectionDisplayed(), "About course section is not displayed");
    }

    @Test(description = "Test Case #3: Open registration page")
    public void testOpenRegistrationPage() {
        HomePage homePage = new HomePage(driver);
        homePage.clickJoinUs();
        String url = homePage.getCuurentUrl();
        System.out.println("Current URL after clicking Join Us: " + url); // Added for debugging
        Assert.assertTrue(url.contains("/register"), "URL does not contain /signup");
    }

    @Test(description = "Test Case #4: Register with an empty username field")
    public void testRegisterEmptyUsername() {
        HomePage homePage = new HomePage(driver);
        homePage.clickJoinUs();
        
        SignupPage signupPage = new SignupPage(driver);
        signupPage.fillFormExceptName("test@example.com", "مصر", "القاهرة", "ذكر", "01000000000", "Password123@");
        signupPage.clickTermsCheckbox();
        signupPage.clickSignup();
        
        Assert.assertTrue(signupPage.isUsernameRequiredErrorDisplayed(), "Validation error message for username is not displayed");
    }

    @Test(description = "Test Case #5: Login with invalid credentials")
    public void testLoginInvalidCredentials() {
        HomePage homePage = new HomePage(driver);
        homePage.clickLogin();
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalid@email.com", "wrongpassword");
        
        Assert.assertNotNull(loginPage.getErrorMessage(), "Error message is not displayed for invalid credentials");
    }

    @Test(description = "Test Case #6: Login with empty fields")
    public void testLoginEmptyFields() {
        HomePage homePage = new HomePage(driver);
        homePage.clickLogin();
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLogin();
        
        Assert.assertNotNull(loginPage.getValErrorMessage1(), "Required fields validation message is not displayed");
        Assert.assertNotNull(loginPage.getValErrorMessage2(), "Required fields validation message is not displayed");
    }

    @Test(description = "Test Case #7: end-to-end")
    public void testEndToEnd() {
        HomePage homePage = new HomePage(driver);
        homePage.clickLogin();
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("kbadawy18@gmail.com", "Karim@123");
        
        homePage.goToAllCourses();
        
        CoursesPage coursesPage = new CoursesPage(driver);
        coursesPage.clickCourse();

        CartPage cartPage= new CartPage(driver);
        Assert.assertEquals(cartPage.SelectedCourseName(), "تحليل البيانات عبر Power BI", "Selected course name in cart does not match expected");
    }

    @Test(description = "Test Case #8: Verify Facebook link")
    public void testVerifyFacebookLink() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        WebElement fbIcon = driver.findElement(By.cssSelector("div[class='flex justify-center gap-3'] > a"));
        fbIcon.click();
        switchToNewWindow();
        Assert.assertTrue(driver.getCurrentUrl().contains("facebook.com"), "URL does not contain facebook.com");
    }

    @Test(description = "Test Case #9: Verify LinkedIn link")
    public void testVerifyLinkedInLink() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        WebElement linkedInIcon = driver.findElement(By.xpath("//a[@href='https://eg.linkedin.com/company/eyouth']//*[name()='svg']"));
        linkedInIcon.click();
        switchToNewWindow();
        Assert.assertTrue(driver.getCurrentUrl().contains("linkedin.com"), "URL does not contain linkedin.com");
    }

    @Test(description = "Test Case #10: Verify YouTube link")
    public void testVerifyInstagramLink() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        WebElement youtubeIcon = driver.findElement(By.xpath("//a[@href='https://www.instagram.com/eyouthlearning/']//*[name()='svg']"));
        youtubeIcon.click();
        switchToNewWindow();
        Assert.assertTrue(driver.getCurrentUrl().contains("youtube.com"), "URL does not contain youtube.com");
    }

    @Test(description = "Test Case #11: Verify course cards UI")
    public void testVerifyCourseCardsUI() {
        HomePage homePage = new HomePage(driver);
        homePage.goToAllCourses();
        
        CoursesPage coursesPage = new CoursesPage(driver);
        Assert.assertTrue(coursesPage.isCourseImageDisplayed(), "Course image is missing");
        Assert.assertTrue(coursesPage.isCourseTitleDisplayed(), "Course title is missing");
        Assert.assertTrue(coursesPage.isInstructorNameDisplayed(), "Instructor name is missing");
        Assert.assertTrue(coursesPage.isSubscribeButtonDisplayed(), "Subscribe button is missing");
    }

    private void switchToNewWindow() {
        String originalWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }
}
